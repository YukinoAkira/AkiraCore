package com.akira.core.api.common

import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

/**
 * 便捷获取注册表的标识符
 */
val <T : Any> Registry<T>.identifier: ResourceLocation get() = this.key().location()

/**
 * 通过字符串获取注册表元素
 * - 不存在则返回 null
 */
fun <T : Any> Registry<T>.get(id: String): T? {
    return this.get(ResourceLocation.tryParse(id))
}

/**
 * 通过标识符获取注册表元素
 * - 不存在则抛出异常
 * @throws NoSuchElementException
 */
fun <T : Any> Registry<T>.require(id: ResourceLocation): T {
    return this.get(id) ?: noSuchElm("Missing entry $id in registry $identifier")
}

/**
 * 通过字符串获取注册表元素
 * - 不存在或字符串格式错误则抛出异常
 * @throws NoSuchElementException
 * @throws IllegalArgumentException
 */
fun <T : Any> Registry<T>.require(id: String): T {
    return this.require(ResourceLocation.tryParse(id) ?: illegalArg("Invalid resource location: $id"))
}

/**
 * 获取元素在其注册表中的标识符
 * - 不存在则抛出异常
 * @throws IllegalArgumentException
 */
fun <T : Any> Registry<T>.keyOf(value: T): ResourceLocation {
    return this.getKey(value) ?: illegalArg("Entry not found in registry $identifier")
}

/**
 * 获取元素在其注册表中的标识符字符串
 * - 不存在则抛出异常
 * @throws IllegalArgumentException
 */
fun <T : Any> Registry<T>.stringKeyOf(value: T): String {
    return this.keyOf(value).toString()
}
