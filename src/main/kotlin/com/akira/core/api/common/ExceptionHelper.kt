package com.akira.core.api.common

fun illegalState(message: String): Nothing = throw IllegalStateException(message)

fun nullPointer(message: String): Nothing = throw NullPointerException(message)

fun illegalArg(message: String): Nothing = throw IllegalArgumentException(message)

fun noSuchElm(message: String): Nothing = throw NoSuchElementException(message)