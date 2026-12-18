package com.akira.core.api.nbt

import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.nbt.Tag

/**
 * 现场构建 NBT 对象并应用
 */
fun CompoundTag.put(key: String, supplier: () -> Tag) {
    this.put(key, supplier())
}

/**
 * 把集合转换为 NBT 列表
 * - 会丢弃转换出来的 null 值
 */
fun <T> Collection<T>.toTagList(transform: (T) -> Tag?): ListTag {
    return mapNotNullTo(ListTag(), transform)
}

/**
 * 把映射表转换为 NBT 列表
 * - 会丢弃转换出来的 null 值
 */
fun <K, V> Map<K, V>.toTagList(transform: (Map.Entry<K, V>) -> Tag?): ListTag {
    return mapNotNullTo(ListTag(), transform)
}

/**
 * 根据类型获取子 NBT 对象
 * - 不存在或类型不匹配将返回 null
 */
inline fun <reified T : Tag> CompoundTag.get(key: String): T? {
    return this.get(key) as? T
}

/**
 * 根据类型获取子 NBT 对象
 * - 不存在或类型不匹配将抛出异常
 * @throws TagParseFailure
 */
inline fun <reified T : Tag> CompoundTag.require(key: String): T {
    return this.get<T>(key) ?: TagParseFailure.fire()
}

/**
 * 遍历 NBT 列表，但只处理类型匹配项
 */
inline fun <reified T : Tag> ListTag.forEach(consumer: (T) -> Unit) {
    this.forEach { if (it is T) consumer(it) }
}