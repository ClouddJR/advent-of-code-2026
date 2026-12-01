package com.clouddjr.advent2026

class Day01(ids: List<Int>) {
    private val sortedIds = ids.groupingBy { it }.eachCount()
        .entries.sortedByDescending { it.value }.map { it.key }

    fun solvePart1(): Int =
        sortedIds
            .take(3)
            .reduce(Int::times)

    fun solvePart2(): Int =
        sortedIds
            .takeLast(3)
            .reduce(Int::times)
}
