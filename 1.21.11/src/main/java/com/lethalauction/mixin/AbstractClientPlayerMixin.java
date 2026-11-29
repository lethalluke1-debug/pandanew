/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_12079$class_10726
 *  net.minecraft.class_12079$class_12081
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_742
 *  net.minecraft.class_7920
 *  net.minecraft.class_8685
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.lethalauction.mixin;

import com.lethalauction.m.K37;
import com.lethalauction.m.K38;
import com.lethalauction.m.K4;
import net.minecraft.class_12079;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={class_742.class})
public abstract class AbstractClientPlayerMixin {
    @Inject(method={"method_52814"}, at={@At(value="RETURN")}, cancellable=true)
    private void lethalauction$customCape(CallbackInfoReturnable<class_8685> cir) {
        if (!K37.e()) {
            return;
        }
        class_742 self = (class_742)(Object)this;
        boolean you = self == class_310.method_1551().field_1724;
        class_8685 skin = (class_8685)cir.getReturnValue();
        // Custom cape only - never override the player's own skin body/model so a
        // changed Minecraft skin always shows in-game.
        class_2960 id = you ? K4.d() : K38.a(self.method_5667(), K37.f());
        if (id != null) {
            class_12079.class_10726 texture = new class_12079.class_10726(id, id);
            cir.setReturnValue(new class_8685((class_12079.class_12081)skin.comp_1626(), (class_12079.class_12081)texture, (class_12079.class_12081)texture, skin.comp_1629(), skin.comp_1630()));
        }
    }
}

