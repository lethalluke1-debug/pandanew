package com.lethalauction.mixin;

import com.lethalauction.m.K9;
import com.lethalauction.m.K65;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * When the watch is raised, render the player's REAL first-person arm (their own
 * skin) into view so the watch overlay (K65) sits on the real wrist, instead of
 * drawing a fake arm. Cancels the normal held-item hands while raised.
 */
@Mixin(value = {ItemInHandRenderer.class})
public abstract class ItemInHandRendererMixin {

    @Invoker("renderPlayerArm")
    public abstract void lethalauction$renderPlayerArm(PoseStack ps, SubmitNodeCollector c, int light, float inverseArmHeight, float attackValue, HumanoidArm arm);

    @Inject(method = {"submitHandsWithItems"}, at = {@At(value = "HEAD")}, cancellable = true)
    private void lethalauction$watchArm(float frameInterp, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, LocalPlayer player, int lightCoords, CallbackInfo ci) {
        try {
            if (!K9.watchEnabled || !K65.isRaised() || player == null) {
                return;
            }
            // watchArm 0 = opposite of main hand (the classic left wrist), 1 = main hand
            HumanoidArm arm = K9.watchArm == 0 ? player.getMainArm().getOpposite() : player.getMainArm();
            poseStack.pushPose();
            // lift the forearm a touch so the wrist is clearly in view
            poseStack.translate(0.0f, 0.12f, 0.06f);
            poseStack.mulPose(Axis.XP.rotationDegrees(-32.0f));
            this.lethalauction$renderPlayerArm(poseStack, submitNodeCollector, lightCoords, 0.0f, 0.0f, arm);
            poseStack.popPose();
            ci.cancel();
        } catch (Throwable t) {
            // on any error, let the normal hand rendering proceed
        }
    }
}
