package com.testmod;

import java.util.List;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class TestMenuScreen extends Screen {
    private static final int MAX_PANEL_W = 380;
    private static final int MAX_PANEL_H = 220;
    private static final int SCREEN_MARGIN = 8;
    private static final int ACCENT_H = 2;
    private static final int HEADER_H = 22;
    private static final int PAD = 6;
    private static final int SIDEBAR_W = 84;
    private static final int TAB_H = 18;
    private static final int TAB_GAP = 2;
    private static final int CARD_H = 34;
    private static final int CARD_GAP = 4;
    private static final int COLUMNS = 2;
    private static final int FONT_H = 9;
    private static final int BUTTON_LEFT = 0;

    private static final int COLOR_PANEL = 0xE0101018;
    private static final int COLOR_ACCENT = 0xFF7C5CFF;
    private static final int COLOR_TAB_ACTIVE = 0xFF24243A;
    private static final int COLOR_CARD = 0xFF1B1B2A;
    private static final int COLOR_CARD_HOVER = 0xFF262640;
    private static final int COLOR_ON = 0xFF3DDC84;
    private static final int COLOR_OFF = 0xFF6B6B80;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_TEXT_DIM = 0xFF9A9AB0;

    private static Category selected = Category.values()[0];

    private int px;
    private int py;
    private int pw;
    private int ph;

    public TestMenuScreen() {
        super(Component.literal("Nova Client"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void layout() {
        pw = Math.min(this.width - SCREEN_MARGIN * 2, MAX_PANEL_W);
        ph = Math.min(this.height - SCREEN_MARGIN * 2, MAX_PANEL_H);
        px = (this.width - pw) / 2;
        py = (this.height - ph) / 2;
    }

    private int bodyTop() {
        return py + HEADER_H + PAD;
    }

    private int contentLeft() {
        return px + PAD + SIDEBAR_W + PAD;
    }

    private int cardWidth() {
        int contentW = px + pw - PAD - contentLeft();
        return (contentW - CARD_GAP * (COLUMNS - 1)) / COLUMNS;
    }

    private int cardX(int index) {
        return contentLeft() + (index % COLUMNS) * (cardWidth() + CARD_GAP);
    }

    private int cardY(int index) {
        return bodyTop() + (index / COLUMNS) * (CARD_H + CARD_GAP);
    }

    private boolean cardVisible(int index) {
        return cardY(index) + CARD_H <= py + ph - PAD;
    }

    private static boolean inside(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    private String fit(String text, int maxWidth) {
        if (this.font.width(text) <= maxWidth) {
            return text;
        }
        String cut = text;
        while (!cut.isEmpty() && this.font.width(cut + "..") > maxWidth) {
            cut = cut.substring(0, cut.length() - 1);
        }
        return cut + "..";
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        layout();

        graphics.fill(px, py, px + pw, py + ph, COLOR_PANEL);
        graphics.fill(px, py, px + pw, py + ACCENT_H, COLOR_ACCENT);
        graphics.text(this.font, "NOVA CLIENT", px + PAD,
            py + ACCENT_H + (HEADER_H - ACCENT_H - FONT_H) / 2, COLOR_ACCENT, true);

        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            int tx = px + PAD;
            int ty = bodyTop() + i * (TAB_H + TAB_GAP);
            boolean active = categories[i] == selected;
            if (active) {
                graphics.fill(tx, ty, tx + SIDEBAR_W, ty + TAB_H, COLOR_TAB_ACTIVE);
                graphics.fill(tx, ty, tx + 2, ty + TAB_H, COLOR_ACCENT);
            }
            graphics.text(this.font, categories[i].displayName(), tx + 8,
                ty + (TAB_H - FONT_H) / 2, active ? COLOR_TEXT : COLOR_TEXT_DIM, true);
        }

        List<ClientModule> modules = ModuleManager.inCategory(selected);
        int cw = cardWidth();
        for (int i = 0; i < modules.size(); i++) {
            if (!cardVisible(i)) {
                break;
            }
            ClientModule module = modules.get(i);
            int x = cardX(i);
            int y = cardY(i);
            boolean hover = inside(mouseX, mouseY, x, y, cw, CARD_H);

            graphics.fill(x, y, x + cw, y + CARD_H, hover ? COLOR_CARD_HOVER : COLOR_CARD);
            graphics.fill(x, y, x + 2, y + CARD_H, module.isEnabled() ? COLOR_ON : COLOR_OFF);

            String status = module.isEnabled() ? "ON" : "OFF";
            int statusW = this.font.width(status);
            graphics.text(this.font, status, x + cw - PAD - statusW, y + 5,
                module.isEnabled() ? COLOR_ON : COLOR_OFF, true);
            graphics.text(this.font, fit(module.name(), cw - PAD * 2 - statusW - 8), x + 8, y + 5,
                COLOR_TEXT, true);
            graphics.text(this.font, fit(module.description(), cw - 16), x + 8, y + 5 + FONT_H + 4,
                COLOR_TEXT_DIM, true);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != BUTTON_LEFT) {
            return super.mouseClicked(event, doubleClick);
        }
        layout();
        double mx = event.x();
        double my = event.y();

        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            int ty = bodyTop() + i * (TAB_H + TAB_GAP);
            if (inside(mx, my, px + PAD, ty, SIDEBAR_W, TAB_H)) {
                selected = categories[i];
                return true;
            }
        }

        List<ClientModule> modules = ModuleManager.inCategory(selected);
        int cw = cardWidth();
        for (int i = 0; i < modules.size(); i++) {
            if (!cardVisible(i)) {
                break;
            }
            if (inside(mx, my, cardX(i), cardY(i), cw, CARD_H)) {
                modules.get(i).toggle();
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }
}
