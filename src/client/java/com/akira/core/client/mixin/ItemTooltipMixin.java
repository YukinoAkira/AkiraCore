package com.akira.core.client.mixin;

import com.akira.core.client.tooltip.ItemTooltipMixinHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStack.TooltipPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(ItemStack.class)
public class ItemTooltipMixin {
    @Shadow
    private static boolean shouldShowInTooltip(int i, TooltipPart part) {
        throw new AssertionError();
    }

    @WrapOperation(
            method = "getTooltipLines",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;shouldShowInTooltip(ILnet/minecraft/world/item/ItemStack$TooltipPart;)Z"
            )
    )
    private boolean onTooltip(
            int i,
            TooltipPart part,
            Operation<Boolean> original,
            @Local(ordinal = 0) List<Component> list
    ) {
        if (part == TooltipPart.MODIFIERS) {
            if (shouldShowInTooltip(i, part)) {
                var self = (ItemStack) (Object) this;
                ItemTooltipMixinHelper.process(self, list);
            }

            return false;
        } else {
            return original.call(i, part);
        }
    }
}
