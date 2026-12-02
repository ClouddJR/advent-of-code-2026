package com.clouddjr.advent2026

class Day02(program: String) {
    private val waypoints = "rvbgyo"

    private val indices = listOf(0) + program.map { waypoints.indexOf(it) }

    fun solvePart1(): Int =
        indices.sumOfDistances()

    fun solvePart2(): Int =
        indices.sorted().sumOfDistances()

    private fun List<Int>.sumOfDistances(): Int =
        zipWithNext().sumOf { (pos, target) -> 6 - (target - pos).mod(6) }
}
