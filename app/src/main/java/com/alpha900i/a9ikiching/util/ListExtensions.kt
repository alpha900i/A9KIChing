package com.alpha900i.a9ikiching.util
/**
 * Returns a new list with the element at the specified [index] replaced by the element [item].
 */
fun <T> List<T>.replaceAt(index: Int, item: T) =
    toMutableList().apply { this[index] = item }

/**
 * Returns a new list with the elements in the specified [range] replaced by the elements of [replacement].
 *
 * @throws IllegalArgumentException if the range is outside the list bounds.
 */
fun <T> List<T>.replaceRange(range: IntRange, replacement: List<T>): List<T> {
    require(range.first in indices && range.last in indices) {
        "Range $range is out of bounds for list of size $size"
    }
    return slice(0 until range.first) + replacement + slice(range.last + 1 until size)
}

/**
 * Returns a new list with elements starting at [start] replaced by the elements of [replacement].
 * range and replacement HAS to be non-empty
 */
fun <T> List<T>.replaceRange(start: Int, replacement: List<T>): List<T> =
    replaceRange(start until start + replacement.size, replacement)