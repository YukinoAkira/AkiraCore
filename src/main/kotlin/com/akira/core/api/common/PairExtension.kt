package com.akira.core.api.common

/**
 * Mojang 库里的 `Pair` 对象
 */
typealias MojangPair<A, B> = com.mojang.datafixers.util.Pair<A, B>

fun <A, B> MojangPair<A, B>.toKotlinPair(): Pair<A, B> {
    return this.first to this.second
}

fun <A, B> Pair<A, B>.toMojangPair(): MojangPair<A, B> {
    return MojangPair(this.first, this.second)
}

/**
 * @see splitPairs
 */
@JvmName("toMapFromMojangPairs")
fun <A, B> Collection<MojangPair<A, B>>.toMap(): Map<A, List<B>> {
    return splitPairs(this, MojangPair<A, B>::getFirst, MojangPair<A, B>::getSecond)
}

/**
 * @see splitPairs
 */
@JvmName("toMapFromKotlinPairs")
fun <A, B> Collection<Pair<A, B>>.toMap(): Map<A, List<B>> {
    return splitPairs(this, Pair<A, B>::first, Pair<A, B>::second)
}

/**
 * 分类集合中的 `Pair` 对象
 * - 以 `Pair.first` 为键来分类
 */
private fun <T, A, B> splitPairs(
    list: Collection<T>,
    first: (T) -> A,
    second: (T) -> B
): Map<A, List<B>> {
    return buildMap<A, MutableList<B>> {
        list.forEach { this.put(first(it), second(it), ::mutableListOf) }
    }
}