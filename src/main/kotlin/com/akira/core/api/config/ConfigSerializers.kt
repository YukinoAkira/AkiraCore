package com.akira.core.api.config

import com.akira.core.api.common.require
import com.akira.core.api.common.stringKeyOf
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind.STRING
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.modules.SerializersModuleBuilder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.entity.ai.attributes.Attribute
import kotlin.reflect.KClass

/**
 * 提供游戏常用类的序列化器
 */
object ConfigSerializers {
    /**
     * 所有已注册的序列化器
     * - 内容会自注册
     * - 对外只读
     * - 应用至 [ConfigManager.engine]
     */
    val entries: List<Entry<*>> field = mutableListOf()

    init {
        register(Attribute::class, BuiltInRegistries.ATTRIBUTE)
    }

    /**
     * 注册针对游戏注册表元素的序列化器
     */
    private fun <T : Any> register(type: KClass<T>, registry: Registry<T>) {
        val serializer = build(type.java.name, registry::stringKeyOf, registry::require)
        entries.add(Entry(type, serializer))
    }

    private fun <T> build(name: String, encode: (T) -> String, decode: (String) -> T): KSerializer<T> {
        return object : KSerializer<T> {
            override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor(name, STRING)

            override fun serialize(encoder: Encoder, value: T) = encoder.encodeString(encode(value))

            override fun deserialize(decoder: Decoder) = decode(decoder.decodeString())
        }
    }

    /**
     * 序列化器条目
     * - 自备安装函数，规避泛型差异
     */
    class Entry<T : Any>(
        val type: KClass<T>,
        val serializer: KSerializer<T>
    ) {
        fun install(builder: SerializersModuleBuilder) {
            builder.contextual(type, serializer)
        }
    }
}