package com.akira.core.config

import com.akira.core.api.config.ConfigManager

object ModConfigs {
    val PERCENT_ATTRIBUTE by lazy {
        ConfigManager.load("percent_attribute", ConfigDefault.PERCENT_ATTRIBUTE)
    }
}