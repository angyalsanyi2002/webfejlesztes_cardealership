package com.local.cardealership.entity;

public enum CarStatus {
    AVAILABLE("Készleten"),
    RESERVED("Lefoglalva"),
    SOLD("Eladva");

    private final String displayName;

    CarStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
