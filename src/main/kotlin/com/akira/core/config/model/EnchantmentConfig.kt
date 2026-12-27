package com.akira.core.config.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceLocation
import net.minecraft.tags.TagKey
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.damagesource.DamageType
import net.minecraft.world.entity.MobType
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation

@Serializable
data class EnchantmentConfig(
    val attribute: @Contextual Attribute,
    val base: Double,
    val operation: Operation,

    /**
     * 是否始终启用
     * - 只要有附魔，就应用属性修饰符
     * - 会直接加入物品的修饰符清单
     * - 为 `true` 时，无视其他条件
     */
    @SerialName("always_enabled") val alwaysEnabled: Boolean = false,

    /**
     * 匹配的伤害类型标签
     */
    @SerialName("damage_type_tags") val damageTypeTags: List<@Contextual ResourceLocation> = emptyList(),

    /**
     * 匹配的生物类型
     */
    @SerialName("mob_types") val mobTypes: List<@Contextual MobType> = emptyList()
) {
    /**
     * 根据上下文推断是否条件匹配
     */
    fun matches(
        mobType: MobType? = null,
        damageSource: DamageSource? = null
    ): Boolean {
        if (this.alwaysEnabled) return true
        if (mobType in this.mobTypes) return true

        damageSource?.let {
            this.damageTypeTags.forEach { id ->
                val tag = TagKey.create(Registries.DAMAGE_TYPE, id)
                if (it.`is`(tag)) return true
            }
        }

        return false
    }

    companion object {
        fun alwaysEnabled(
            attribute: Attribute,
            base: Double,
            operation: Operation = Operation.ADDITION
        ): EnchantmentConfig {
            return EnchantmentConfig(attribute, base, operation, alwaysEnabled = true)
        }

        fun mobTyped(
            attribute: Attribute,
            base: Double,
            type: MobType,
            operation: Operation = Operation.ADDITION
        ): EnchantmentConfig {
            return EnchantmentConfig(attribute, base, operation, mobTypes = listOf(type))
        }

        fun damageTagTyped(
            attribute: Attribute,
            base: Double,
            tag: TagKey<DamageType>,
            operation: Operation = Operation.ADDITION
        ): EnchantmentConfig {
            return EnchantmentConfig(attribute, base, operation, damageTypeTags = listOf(tag.location))
        }
    }
}