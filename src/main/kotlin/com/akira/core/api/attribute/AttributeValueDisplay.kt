package com.akira.core.api.attribute

import com.akira.core.api.common.stringKeyOf
import com.akira.core.config.ModConfigs
import net.minecraft.ChatFormatting
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation
import java.text.DecimalFormat

/**
 * 将属性值按格式显示在游戏中的工具类
 */
class AttributeValueDisplay(
    val attribute: Attribute,
    val amount: Double,
    val operation: Operation
) {
    /**
     * 百分比乘数，从配置文件读取
     * - 不为 null 时，乘以该值并显示为百分比
     * - 为 null 时，正常显示属性值
     */
    val scaleFactor: Double?

    /**
     * 属性值显示的颜色
     * - 累加类：小于 0 红色，否则绿色
     * - 连乘类：小于 1 红色，否则绿色
     */
    val color: ChatFormatting

    init {
        val config = ModConfigs.PERCENT_ATTRIBUTE
        val threshold = if (operation != Operation.MULTIPLY_TOTAL) 0 else 1

        scaleFactor = config[BuiltInRegistries.ATTRIBUTE.stringKeyOf(attribute)]
        color = if (amount >= threshold) ChatFormatting.GREEN else ChatFormatting.RED
    }

    /**
     * 根据输入参数构建属性值文本组件
     */
    fun build(): Component {
        return Component.literal(this.format()).withStyle(this.color)
    }

    /**
     * 根据 [Operation] 匹配显示格式
     */
    private fun format(): String {
        return when (operation) {
            Operation.ADDITION -> Format.process(amount, this.scaleFactor)
            Operation.MULTIPLY_BASE -> Format.process(amount, 100.0)
            Operation.MULTIPLY_TOTAL -> Format.processMultiplication(amount)
        }
    }

    object Format {
        val ADDITIVE = DecimalFormat("+#,##0.##;-#,##0.##")
        val MULTIPLICATIVE = DecimalFormat("#,##0.##")

        fun process(source: Double, factor: Double?): String {
            return factor?.let { "${ADDITIVE.format(source * it)}%" } ?: ADDITIVE.format(source)
        }

        fun processMultiplication(source: Double): String {
            return "${MULTIPLICATIVE.format(source)}x"
        }
    }
}
