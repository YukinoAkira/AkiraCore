package com.akira.core.client.tooltip

import com.akira.core.api.attribute.AttributeDataUtils
import com.akira.core.api.attribute.AttributeDisplay
import com.akira.core.api.common.MojangPair
import com.akira.core.api.common.toMap
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier

object PotionTooltipMixinHelper {
    @JvmStatic
    fun process(
        modifiers: List<MojangPair<Attribute, AttributeModifier>>,
        list: MutableList<Component>
    ) {
        val rawMap = modifiers.toMap()
        if (rawMap.isEmpty()) return

        val dataMap = AttributeDataUtils.fromMap(rawMap)
        if (dataMap.isEmpty()) return

        AttributeDisplay.acceptHeader("potion.whenDrank", list::add)
        AttributeDisplay.acceptLines(dataMap, list::add)
    }
}