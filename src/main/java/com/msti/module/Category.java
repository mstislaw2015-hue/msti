package com.msti.module;

public enum Category {
    COMBAT("Combat"), VISUAL("Visual"), PLAYER("Player"), ACCOUNT("Account");

    public final String title;
    Category(String title) { this.title = title; }
}
