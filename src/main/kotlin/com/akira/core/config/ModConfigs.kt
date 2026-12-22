package com.akira.core.config

import com.akira.core.api.config.ConfigManager
import kotlinx.serialization.Contextual
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.Attributes.*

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
}