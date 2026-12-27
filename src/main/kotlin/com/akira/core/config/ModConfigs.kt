package com.akira.core.config

import com.akira.core.api.config.ConfigManager
import com.akira.core.config.model.EnchantmentConfig
import kotlinx.serialization.Contextual
import net.minecraft.tags.DamageTypeTags.*
import net.minecraft.world.entity.MobType.*
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE
import net.minecraft.world.entity.ai.attributes.Attributes.*
import net.minecraft.world.item.enchantment.Enchantment
import net.minecraft.world.item.enchantment.Enchantments.*

object ModConfigs {
    val PERCENT_ATTRIBUTE by lazy {
        ConfigManager.load("percent_attribute") {
            buildMap<@Contextual Attribute, Double> {
                this[MOVEMENT_SPEED] = 1000.0
                this[ATTACK_SPEED] = 25.0
                this[KNOCKBACK_RESISTANCE] = 100.0
            }
        }
    }

    val ENCHANTMENTS by lazy {
        ConfigManager.load("enchantments") {
            buildMap<@Contextual Enchantment, EnchantmentConfig> {
                this[SHARPNESS] = EnchantmentConfig.alwaysEnabled(ATTACK_DAMAGE, 0.1, MULTIPLY_BASE)
                this[ALL_DAMAGE_PROTECTION] = EnchantmentConfig.alwaysEnabled(ARMOR, 1.5)

                this[SMITE] = EnchantmentConfig.mobTyped(ATTACK_DAMAGE, 0.2, UNDEAD, MULTIPLY_BASE)
                this[BANE_OF_ARTHROPODS] = EnchantmentConfig.mobTyped(ATTACK_DAMAGE, 0.2, ARTHROPOD, MULTIPLY_BASE)
                this[IMPALING] = EnchantmentConfig.mobTyped(ATTACK_DAMAGE, 0.2, WATER, MULTIPLY_BASE)

                this[FIRE_PROTECTION] = EnchantmentConfig.damageTagTyped(ARMOR_TOUGHNESS, 4.0, IS_FIRE)
                this[FALL_PROTECTION] = EnchantmentConfig.damageTagTyped(ARMOR_TOUGHNESS, 4.0, IS_FALL)
                this[BLAST_PROTECTION] = EnchantmentConfig.damageTagTyped(ARMOR, 3.0, IS_EXPLOSION)
                this[PROJECTILE_PROTECTION] = EnchantmentConfig.damageTagTyped(ARMOR, 3.0, IS_PROJECTILE)
            }
        }
    }
}