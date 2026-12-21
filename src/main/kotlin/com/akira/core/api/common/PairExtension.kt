package com.akira.core.api.common

typealias MojangPair<A, B> = com.mojang.datafixers.util.Pair<A, B>

fun <A, B> MojangPair<A, B>.toKotlinPair(): Pair<A, B> {
    return this.first to this.second
}

fun <A, B> Pair<A, B>.toMojangPair(): MojangPair<A, B> {
    return MojangPair(this.first, this.second)
}

@JvmName("toMapFromMojangPairs")
fun <A, B> Collection<MojangPair<A, B>>.toMap(): Map<A, List<B>> {
    return splitPair(this, MojangPair<A, B>::getFirst, MojangPair<A, B>::getSecond)
}

@JvmName("toMapFromKotlinPairs")
fun <A, B> Collection<Pair<A, B>>.toMap(): Map<A, List<B>> {
    return splitPair(this, Pair<A, B>::first, Pair<A, B>::second)
}

private fun <T, A, B> splitPair(
    list: Collection<T>,
    first: (T) -> A,
    second: (T) -> B
): Map<A, List<B>> {
    return buildMap<A, MutableList<B>> {
        list.forEach { this.put(first(it), second(it), ::mutableListOf) }
    }
}