package com.akira.core.api.nbt

import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag

/**
 * NBT 构建器
 * - 让 NBT 对象的构建和填充更连续
 */
object Tags {
    fun list(action: ListTag.() -> Unit): ListTag {
        return ListTag().apply(action)
    }

    fun compound(action: CompoundTag.() -> Unit): CompoundTag {
        return CompoundTag().apply(action)
    }
}