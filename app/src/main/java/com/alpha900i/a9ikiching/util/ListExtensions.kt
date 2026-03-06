package com.alpha900i.a9ikiching.util

fun <T> List<T>.withItemAt(index: Int, item: T) =
    toMutableList().apply { this[index] = item }