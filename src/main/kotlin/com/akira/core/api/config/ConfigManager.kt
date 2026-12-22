package com.akira.core.api.config

import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule

object ConfigManager {
    /**
     * Json 处理引擎
     * - 应用 [ConfigSerializers] 的序列化器
     */
    val engine = Json {
        serializersModule = SerializersModule {
            ConfigSerializers.entries.forEach {
                it.install(this)
            }
        }

        prettyPrint = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    /**
     * 加载一个配置文件，并返回配置值
     * - 初次创建时，返回默认值
     * - 发生错误时，静默回退至默认值
     */
    inline fun <reified T> load(name: String, default: () -> T): T {
        val loader = ConfigLoader(
            name,
            default(),
            engine::encodeToString,
            engine::decodeFromString
        )

        return loader.load()
    }
}