package com.msti.gui;

import com.mojang.blaze3d.platform.InputConstants;
import com.msti.Msti;
import com.msti.module.Category;
import com.msti.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class ClickGui extends Screen {
    private static final int W = 150, H = 20, GAP = 4;
    private Module hovered;

    public ClickGui() { super(Component.literal("Msti")); }

    private int colX(int i) { return 20 + i * (W + 14); }

    private static void glass(GuiGraphics g, int x, int y, int w, int h, boolean on, boolean hover) {
        int fill = on ? 0x55FFFFFF : (hover ? 0x38FFFFFF : 0x22FFFFFF);
        g.fill(x, y, x + w, y + h, fill);
        int border = 0x66FFFFFF;
        g.fill(x, y, x + w, y + 1, border);
        g.fill(x, y + h - 1, x + w, y + h, border);
        g.fill(x, y, x + 1, y + h, border);
        g.fill(x + w - 1, y, x + w, y + h, border);
    }

    private static String text(Module m) {
        if (m.bind < 0) return m.label();
        return m.label() + " [" + InputConstants.getKey(m.bind, 0).getDisplayName().getString() + "]";
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        hovered = null;
        Category[] cats = Category.values();
        for (int i = 0; i < cats.length; i++) {
            int x = colX(i), y = 20;
            glass(g, x, y, W, H, false, false);
            g.drawCenteredString(font, cats[i].title, x + W / 2, y + 6, 0xFFFFFF);
            y += H + GAP;
            for (Module m : Msti.MODULES.in(cats[i])) {
                boolean hover = mx >= x && mx < x + W && my >= y && my < y + H;
                if (hover) hovered = m;
                glass(g, x, y, W, H, m.isEnabled(), hover);
                g.drawCenteredString(font, text(m), x + W / 2, y + 6, m.isEnabled() ? 0xFFFFFF : 0xBBBBBB);
                y += H + GAP;
            }
        }
        super.render(g, mx, my, pt);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        Category[] cats = Category.values();
        for (int i = 0; i < cats.length; i++) {
            int x = colX(i), y = 20 + H + GAP;
            for (Module m : Msti.MODULES.in(cats[i])) {
                if (mx >= x && mx < x + W && my >= y && my < y + H) {
                    if (button == 0) m.click();
                    else if (button == 1) m.rightClick();
                    else if (button == 2) m.middleClick();
                    return true;
                }
                y += H + GAP;
            }
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean keyPressed(int key, int scan, int mods) {
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) { onClose(); return true; }
        if (key != GLFW.GLFW_KEY_ESCAPE && hovered != null) {
            boolean clear = key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE;
            hovered.bind = clear ? -1 : key;
            return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
