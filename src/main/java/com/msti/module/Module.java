package com.msti.module;

public abstract class Module {
    public final String name;
    public final Category category;
    private boolean enabled;
    public int bind = -1;

    protected Module(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    public boolean isEnabled() { return enabled; }

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
    }

    public void click() { toggle(); }
    public void rightClick() {}
    public void middleClick() {}
    public String label() { return name; }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
}
