package com.akira.core.api.attribute

import com.google.common.collect.Multimap
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier

object AttributeDataUtils {
    /**
     * 简化原版的属性映射表
     * - 跳过值为零的属性修饰符
     * - [Attribute] 存在：列表必有值
     * - [Attribute] 不存在：无值
     */
    fun fromMap(map: Map<Attribute, Collection<AttributeModifier>>): Map<Attribute, AttributeData> {
        return buildMap {
            for ([attribute, modifiers] in map) {
                var data: AttributeData? = null

                for (modifier in modifiers) {
                    if (modifier.isInert) continue
                    if (data == null) data = AttributeData()
                    data.put(modifier)
                }

                data?.let { this.put(attribute, it) }
            }
        }
    }

    /**
     * @see fromMap
     */
    fun fromMultimap(multimap: Multimap<Attribute, AttributeModifier>): Map<Attribute, AttributeData> {
        return this.fromMap(multimap.asMap())
    }
}