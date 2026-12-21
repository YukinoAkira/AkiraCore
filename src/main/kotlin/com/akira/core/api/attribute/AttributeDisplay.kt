package com.akira.core.api.attribute

import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation

/**
 * 将属性条目按格式显示在游戏中的工具类
 */
object AttributeDisplay {
    /**
     * 每个条目的通用开头格式符
     */
    const val MARKER = "\u25cf"

    /**
     * 生成标题，如槽位、生效条件等
     * @param key 标题的翻译键
     */
    fun acceptHeader(key: String, consumer: (Component) -> Unit) {
        consumer(Component.empty())
        consumer(Component.translatable(key).withStyle(ChatFormatting.GRAY))
    }

    /**
     * 生成单个属性修饰符条目
     */
    fun acceptLine(
        attribute: Attribute,
        operation: Operation,
        amount: Double,
        consumer: (Component) -> Unit
    ) {
        val name = Component.translatable(attribute.descriptionId)
        val value = AttributeValueDisplay(attribute, amount, operation).build()

        val key = "attribute.deepseekmmo.tooltip.${operation.serializedName}"
        val line = Component.translatable(key, name, value).withStyle(ChatFormatting.GRAY)
        val marker = Component.literal("$MARKER ").withStyle(ChatFormatting.DARK_GRAY)

        consumer(marker.append(line))
    }

    /**
     * 批量生成属性修饰符条目
     */
    fun acceptLines(map: Map<Attribute, AttributeData>, consumer: (Component) -> Unit) {
        map.forEachSorted { attribute, data ->
            data.entries.keys.forEach {
                acceptLine(attribute, it, data.calculate(it), consumer)
            }
        }
    }
}