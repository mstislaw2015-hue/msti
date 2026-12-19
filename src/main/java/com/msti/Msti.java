package com.msti;

import com.msti.gui.ClickGui;
import com.msti.module.Module;
import com.msti.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod("msti")
public class Msti {
    public static final ModuleManager MODULES = new ModuleManager();

    @Mod.EventBusSubscriber(modid = "msti", value = Dist.CLIENT)
    public static class Events {
        @SubscribeEvent
        public static void onKey(InputEvent.Key e) {
            Minecraft mc = Minecraft.getInstance();
            if (e.getAction() != GLFW.GLFW_PRESS || mc.screen != null) return;
            if (e.getKey() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
                mc.setScreen(new ClickGui());
                return;
            }
            for (Module m : MODULES.all) {
                if (m.bind == e.getKey()) m.click();
            }
        }

        @SubscribeEvent
        public static void onTick(TickEvent.ClientTickEvent e) {
            if (e.phase == TickEvent.Phase.END && Minecraft.getInstance().player != null) MODULES.tick();
        }
    }
}
