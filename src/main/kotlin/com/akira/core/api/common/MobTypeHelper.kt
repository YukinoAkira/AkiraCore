package com.akira.core.api.common

import net.minecraft.world.entity.MobType
import net.minecraft.world.entity.MobType.*

private const val defaultKey = "undefined"
private val defaultValue: MobType = UNDEFINED

private val byKey = buildMap<String, MobType> {
    this["undead"] = UNDEAD
    this["arthropod"] = ARTHROPOD
    this["water"] = WATER
    this["illager"] = ILLAGER
    this[defaultKey] = defaultValue
}

private val byValue = byKey.entries.associate { it.value to it.key }

/**
 * 获取生物类型的字符串形式
 * - 用于序列化
 * - 与 [mobTypeOf] 对称
 * - 未知类型将返回 [defaultKey]
 */
fun MobType.toKeyString() = byValue[this] ?: defaultKey

/**
 * 把字符串解析成生物类型
 * - 用于反序列化
 * - 与 [MobType.toKeyString] 对称
 * - 未知字符串将返回 [defaultValue]
 */
fun mobTypeOf(key: String) = byKey[key] ?: defaultValue