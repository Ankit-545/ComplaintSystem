package com.example.SCMS.Model;

public enum CategoryType {
    DAMAGE("Damage"),
    WRONG_PRODUCT("Wrong Product"),
    DELAY("Delay");

    private final String displayName;

    CategoryType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}