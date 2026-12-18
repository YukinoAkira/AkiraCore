package com.akira.core.api.config

import com.akira.core.AkiraCore.MOD_ID
import com.akira.core.AkiraCore.logger
import net.fabricmc.loader.api.FabricLoader
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption

/**
 * 配置文件加载器
 * - 封装初始化、读取、存储等操作
 *
 * 本类为工具类，请勿直接实例化
 * - 请使用 [ConfigManager.load]
 */
class ConfigLoader<T>(
    val name: String,
    val default: T,
    val encoder: (T) -> String,
    val decoder: (String) -> T
) {
    val path = this.generatePath()

    fun load(): T {
        if (!Files.exists(path)) {
            this.createNew()
            return default
        } else {
            return this.loadExisting()
        }
    }

    /**
     * 基于默认值创建新的配置文件
     */
    private fun createNew() {
        try {
            Files.createDirectories(path.parent)
            Files.writeString(path, encoder(default))

            logger.info("Default config initialized: $name")
        } catch (exception: Exception) {
            logger.error("Failed to save default config: $name", exception)
        }
    }

    /**
     * 从现有的配置文件中读取
     */
    private fun loadExisting(): T {
        try {
            val decoded = decoder(Files.readString(path))

            logger.info("Config loaded successfully: $name")
            return decoded
        } catch (exception: Exception) {
            moveBadConfig()
            logger.error("Failed to load config: $name. Using default instead.", exception)
            return default
        }
    }

    /**
     * 将格式错误的配置文件重命名
     * - 在名称末尾添加 .bak
     */
    private fun moveBadConfig() {
        try {
            Files.move(
                path,
                path.resolveSibling("$name.json.bak"),
                StandardCopyOption.REPLACE_EXISTING
            )
        } catch (exception: Exception) {
            logger.error("Failed to rename the bad config file: $name", exception)
        }
    }

    private fun generatePath(): Path {
        val loader = FabricLoader.getInstance()
        return loader.configDir.resolve("$MOD_ID/$name.json")
    }
}