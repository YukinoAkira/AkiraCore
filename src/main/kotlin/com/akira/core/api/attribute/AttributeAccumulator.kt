package com.akira.core.api.attribute

import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation

/**
 * 属性值累加器
 * - 复刻原版各 [Operation] 的累加机制
 */
class AttributeAccumulator(
    val initial: Double,
    val combine: (Double, Double) -> Double
) {
    private var amount = initial

    fun accept(newAmount: Double): AttributeAccumulator {
        amount = combine(amount, newAmount)
        return this
    }

    fun accept(newAmounts: Iterable<Double>): AttributeAccumulator {
        newAmounts.forEach(this::accept)
        return this
    }

    fun get(): Double {
        return amount
    }

    companion object {
        /**
         * 累加类 [Operation] 的累加方式
         */
        val ADDITIVE: (Double, Double) -> Double = { original, new -> original + new }

        /**
         * 连乘类 [Operation] 的累加方式
         */
        val MULTIPLICATIVE: (Double, Double) -> Double = { original, new -> original * (1 + new) }

        /**
         * 自动匹配初始值和累加方式
         */
        fun of(operation: Operation) = when (operation) {
            Operation.MULTIPLY_TOTAL -> AttributeAccumulator(1.0, MULTIPLICATIVE)
            else -> AttributeAccumulator(0.0, ADDITIVE)
        }
    }
}