package com.testmod;

public enum Category {
    RENDER("Render"),
    OPTIMIZATION("Optimization");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }
}
