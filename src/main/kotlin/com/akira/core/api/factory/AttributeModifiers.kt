package com.akira.core.api.factory

import com.akira.core.api.common.stringKeyOf
import com.akira.core.config.model.EnchantmentConfig
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.entity.ai.attributes.AttributeModifier
import net.minecraft.world.item.enchantment.Enchantment

/**
 * 属性修饰符工厂
 * - 统一属性修饰符的构建
 * - 根据用途分类
 */
object AttributeModifiers {
    fun enchantment(
        enchantment: Enchantment,
        level: Int,
        slot: EquipmentSlot,
        config: EnchantmentConfig
    ): AttributeModifier {
        val enchantmentId = BuiltInRegistries.ENCHANTMENT.stringKeyOf(enchantment)
        val name = "Enchantment $enchantmentId $level for ${slot.serializedName}"
        val id = UniqueIds.specified(name)
        return AttributeModifier(id, name, config.base * level, config.operation)
    }
}