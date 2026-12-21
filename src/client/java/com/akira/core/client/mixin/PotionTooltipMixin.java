package com.akira.core.client.mixin;

import com.akira.core.client.tooltip.PotionTooltipMixinHelper;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.alchemy.PotionUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PotionUtils.class)
public class PotionTooltipMixin {
    @ModifyExpressionValue(
            method = "addPotionTooltip(Ljava/util/List;Ljava/util/List;FF)V",
            at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z", ordinal = 1)
    )
    private static boolean onEmptyDetection(boolean original) {
        return true;
    }

    @Inject(method = "addPotionTooltip(Ljava/util/List;Ljava/util/List;FF)V", at = @At("TAIL"))
    private static void onTooltip(
            List<MobEffectInstance> effects,
            List<Component> result,
            float durationFactor,
            float tickRate,
            CallbackInfo ci,
            @Local(ordinal = 2) List<Pair<Attribute, AttributeModifier>> modifiers
    ) {
        PotionTooltipMixinHelper.process(modifiers, result);
    }
}
