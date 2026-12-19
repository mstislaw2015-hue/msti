package com.msti.module.impl;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.msti.module.Category;
import com.msti.module.Module;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class Animations extends Module {
    private static final String[] MODES = {"Chop", "Spin", "Low"};
    private int mode = 0;

    public Animations() { super("Animations", Category.VISUAL); }

    @Override
    public void rightClick() { mode = (mode + 1) % MODES.length; }

    @Override
    public String label() { return name + " " + MODES[mode]; }

    @Override
    protected void onEnable() { MinecraftForge.EVENT_BUS.register(this); }

    @Override
    protected void onDisable() { MinecraftForge.EVENT_BUS.unregister(this); }

    @SubscribeEvent
    public void onHand(RenderHandEvent e) {
        if (e.getHand() != InteractionHand.MAIN_HAND) return;
        PoseStack ps = e.getPoseStack();
        float p = e.getSwingProgress();
        if (mode == 0) {
            if (p > 0) {
                float s = Mth.sin(p * (float) Math.PI);
                ps.mulPose(Axis.XP.rotationDegrees(-s * 60f));
                ps.translate(0.0, -s * 0.2, 0.0);
            }
        } else if (mode == 1) {
            if (p > 0) ps.mulPose(Axis.ZP.rotationDegrees(p * 360f));
        } else {
            ps.translate(0.0, -0.2, 0.0);
            ps.mulPose(Axis.XP.rotationDegrees(-15f));
        }
    }
}
