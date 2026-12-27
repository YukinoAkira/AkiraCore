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
    @SerialName("always_enabled") val alwaysEnabled: Boolean = false,
    @SerialName("damage_type_tags") val damageTypeTags: List<@Contextual ResourceLocation> = emptyList(),
    @SerialName("mob_types") val mobTypes: List<@Contextual MobType> = emptyList()
) {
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

    fun amountFor(level: Int): Double {
        return level * this.base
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