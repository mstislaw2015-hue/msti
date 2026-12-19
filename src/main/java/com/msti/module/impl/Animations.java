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
    private static final String[] MODES = {"Chop", "Spin", "Low", "Slash", "Stab", "Smash", "Whip", "Wave", "Orbit"};
    private int mode = 0;

    public Animations() { super("Animations", Category.VISUAL); }

    @Override
    public void rightClick() { mode = (mode + 1) % MODES.length; }

    @Override
    public void middleClick() { mode = (mode + MODES.length - 1) % MODES.length; }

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
        float s = Mth.sin(p * (float) Math.PI);
        switch (mode) {
            case 0 -> {
                if (p > 0) {
                    ps.mulPose(Axis.XP.rotationDegrees(-s * 60f));
                    ps.translate(0.0, -s * 0.2, 0.0);
                }
            }
            case 1 -> {
                if (p > 0) ps.mulPose(Axis.ZP.rotationDegrees(p * 360f));
            }
            case 2 -> {
                ps.translate(0.0, -0.2, 0.0);
                ps.mulPose(Axis.XP.rotationDegrees(-15f));
            }
            case 3 -> { // diagonal slash across the screen
                if (p > 0) {
                    ps.translate(-s * 0.35, s * 0.1, -s * 0.1);
                    ps.mulPose(Axis.YP.rotationDegrees(s * 55f));
                    ps.mulPose(Axis.ZP.rotationDegrees(-s * 70f));
                }
            }
            case 4 -> { // thrust forward
                if (p > 0) {
                    ps.translate(0.0, 0.0, -s * 0.7);
                    ps.mulPose(Axis.XP.rotationDegrees(-s * 15f));
                }
            }
            case 5 -> { // overhead smash
                if (p > 0) {
                    float up = Mth.sin(Math.min(p, 0.4f) / 0.4f * (float) Math.PI / 2f);
                    float down = p > 0.4f ? Mth.sin((p - 0.4f) / 0.6f * (float) Math.PI / 2f) : 0f;
                    float a = up * 40f - down * 110f;
                    ps.translate(0.0, up * 0.25 - down * 0.35, -down * 0.2);
                    ps.mulPose(Axis.XP.rotationDegrees(a));
                }
            }
            case 6 -> { // quick whip with a wobble
                if (p > 0) {
                    ps.mulPose(Axis.ZP.rotationDegrees(Mth.sin(p * (float) Math.PI * 3f) * 35f));
                    ps.translate(0.0, -s * 0.15, 0.0);
                }
            }
            case 7 -> { // sword rests low and waves on a hit
                ps.translate(0.0, -0.15, 0.0);
                if (p > 0) ps.mulPose(Axis.YP.rotationDegrees(Mth.sin(p * (float) Math.PI * 2f) * 40f));
            }
            default -> { // orbit around the screen centre
                if (p > 0) {
                    float a = p * (float) Math.PI * 2f;
                    ps.translate(Mth.sin(a) * 0.25, (1f - Mth.cos(a)) * 0.15, 0.0);
                    ps.mulPose(Axis.ZP.rotationDegrees(Mth.sin(a) * 30f));
                }
            }
        }
    }
}
