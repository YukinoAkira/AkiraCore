package com.akira.core.api.config

import com.akira.core.api.common.mobTypeOf
import com.akira.core.api.common.require
import com.akira.core.api.common.stringKeyOf
import com.akira.core.api.common.toKeyString
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind.STRING
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.modules.SerializersModuleBuilder
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.entity.MobType
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.item.enchantment.Enchantment
import kotlin.reflect.KClass

/**
 * 提供游戏常用类的序列化器
 */
object ConfigSerializers {
    private typealias Encode<T> = (T) -> String
    private typealias Decode<T> = (String) -> T

    /**
     * 所有已注册的序列化器
     * - 内容会自注册
     * - 对外只读
     * - 应用至 [ConfigManager.engine]
     */
    val entries: List<Entry<*>> field = mutableListOf()

    init {
        register(Attribute::class, BuiltInRegistries.ATTRIBUTE)
        register(Enchantment::class, BuiltInRegistries.ENCHANTMENT)
        register(ResourceLocation::class, ResourceLocation::toString, ::ResourceLocation)
        register(MobType::class, MobType::toKeyString, ::mobTypeOf)
    }

    private fun <T : Any> register(type: KClass<T>, registry: Registry<T>) {
        register(type, registry::stringKeyOf, registry::require)
    }

    private fun <T : Any> register(type: KClass<T>, encode: Encode<T>, decode: Decode<T>) {
        build(type.java.name, encode, decode).let { entries.add(Entry(type, it)) }
    }

    /**
     * 根据编码和解码方式构建序列化器
     */
    private fun <T> build(name: String, encode: Encode<T>, decode: Decode<T>): KSerializer<T> {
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