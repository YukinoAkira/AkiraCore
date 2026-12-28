package com.akira.core.api.common

import java.util.*
import kotlin.reflect.KClass

fun <K : Enum<K>, V> EnumMap(type: KClass<K>): EnumMap<K, V> {
    return EnumMap(type.java)
}

fun <K, V, C : MutableCollection<V>> MutableMap<K, C>.put(key: K, value: V, factory: () -> C) {
    this.getOrPut(key, factory).add(value)
}

fun <K, V, C : Collection<V>> Map<K, C>.forEachFlat(action: (K, V) -> Unit) {
    this.forEach { [key, values] -> values.forEach { action(key, it) } }
}