package com.akira.core

import net.fabricmc.api.ModInitializer
import net.minecraft.resources.ResourceLocation
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object AkiraCore : ModInitializer {
    const val MOD_ID: String = "akiracore"
    val logger: Logger = LoggerFactory.getLogger(MOD_ID)

    override fun onInitialize() {}

    fun id(path: String) = ResourceLocation(MOD_ID, path)
}
