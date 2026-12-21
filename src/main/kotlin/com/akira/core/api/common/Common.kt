package com.akira.core.api.common

import java.util.*
import kotlin.reflect.KClass

fun <K : Enum<K>, V> EnumMap(type: KClass<K>): EnumMap<K, V> {
    return EnumMap(type.java)
}