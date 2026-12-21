package com.akira.core.api.attribute

import com.akira.core.api.common.keyOf
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier

/**
 * 判断该修饰符值是否为零
 * - 零值修饰符不影响计算结果
 */
val AttributeModifier.isInert get() = this.amount == 0.0

/**
 * 遍历排序后的属性映射表
 */
fun <T> Map<Attribute, T>.forEachSorted(action: (Attribute, T) -> Unit) {
    this.entries
        .sortedBy { BuiltInRegistries.ATTRIBUTE.keyOf(it.key).path }
        .forEach { action(it.key, it.value) }
}