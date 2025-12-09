package com.local.cardealership.entity;

public enum ReservationStatus {
    PENDING("Függőben"),
    APPROVED("Elfogadva"),
    REJECTED("Elutasítva");

    private final String displayName;

    ReservationStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
