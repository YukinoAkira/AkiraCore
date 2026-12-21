package com.akira.core.api.attribute

import com.akira.core.api.common.EnumMap
import com.akira.core.api.nbt.*
import kotlinx.serialization.Serializable
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.DoubleTag
import net.minecraft.nbt.IntTag
import net.minecraft.nbt.ListTag
import net.minecraft.world.entity.ai.attributes.AttributeInstance
import net.minecraft.world.entity.ai.attributes.AttributeModifier
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.*

/**
 * 属性数据类（基础值、修饰符值）
 * - 可被序列化
 * - 可进行值对比
 */
@Serializable
data class AttributeData(
    var base: Double = 0.0,
    private val map: MutableMap<Operation, MutableList<Double>> = EnumMap(Operation::class)
) {
    /**
     * 供外界获取修饰符值
     * - 只读，修改需要走 [put]
     * - [Operation] 存在：列表必有值
     * - [Operation] 不存在：无值
     */
    val entries: Map<Operation, List<Double>> get() = map

    fun put(operation: Operation, amount: Double) {
        map[operation]?.let {
            it.add(amount)
            return
        }

        map[operation] = mutableListOf(amount)
    }

    /**
     * 读取现有修饰符对象的值并添加
     * - 仅读取 [Operation] 和数值
     * - 其名称和 UUID 将被忽略
     */
    fun put(modifier: AttributeModifier) {
        this.put(modifier.operation, modifier.amount)
    }

    /**
     * 合并对应 [Operation] 的修饰符值
     * - 若无值，累加类返回 0，连乘类返回 1
     * - 返回值可直接用于参与运算
     */
    fun calculate(operation: Operation): Double {
        return AttributeAccumulator.of(operation)
            .accept(map[operation] ?: emptyList())
            .get()
    }

    /**
     * 计算整个属性的值
     * - 没有缓存，结果是即时运算的
     */
    fun calculate(): Double {
        val addition = this.calculate(ADDITION)
        val multiplyBase = this.calculate(MULTIPLY_BASE)
        val multiplyTotal = this.calculate(MULTIPLY_TOTAL)
        return (base + addition) * (1 + multiplyBase) * multiplyTotal
    }

    /**
     * 把内容储存在 NBT 对象
     * - 与 [AttributeData.parse] 对称
     */
    fun save(): CompoundTag {
        return Tags.compound {
            this.putDouble("base", base)
            this.put("modifiers") {
                map.toTagList { [operation, amounts] ->
                    Tags.compound {
                        this.putInt("operation", operation.ordinal)
                        this.put("amounts", amounts.toTagList(DoubleTag::valueOf))
                    }
                }
            }
        }
    }

    companion object {
        fun copyOf(attribute: AttributeInstance): AttributeData {
            return AttributeData(attribute.baseValue).apply {
                attribute.modifiers.forEach(this::put)
            }
        }

        /**
         * 从 NBT 对象中读取
         * - 与 [AttributeData.save] 对称
         */
        fun parse(root: CompoundTag): AttributeData? {
            return TagParseFailure.attempt {
                AttributeData().apply {
                    this.base = root.require<DoubleTag>("base").asDouble

                    root.require<ListTag>("modifiers")
                        .forEach<CompoundTag> { tag ->
                            val ordinal = tag.require<IntTag>("operation").asInt
                            val operation = Operation.entries[ordinal]

                            tag.require<ListTag>("amounts")
                                .forEach<DoubleTag> { this.put(operation, it.asDouble) }
                        }
                }
            }
        }
    }
}
