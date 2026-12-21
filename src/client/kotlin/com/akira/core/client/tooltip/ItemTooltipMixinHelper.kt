package com.akira.core.client.tooltip

import com.akira.core.api.attribute.AttributeDataUtils
import com.akira.core.api.attribute.AttributeDisplay
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.item.ItemStack

object ItemTooltipMixinHelper {
    @JvmStatic
    fun process(item: ItemStack, list: MutableList<Component>) {
        for (slot in EquipmentSlot.entries) {
            val modifiers = item.getAttributeModifiers(slot)
            if (modifiers.isEmpty) continue

            val dataMap = AttributeDataUtils.fromMultimap(modifiers)
            if (dataMap.isEmpty()) continue

            val key = "item.modifiers.${slot.serializedName}"
            AttributeDisplay.acceptHeader(key, list::add)
            AttributeDisplay.acceptLines(dataMap, list::add)
        }
    }
}