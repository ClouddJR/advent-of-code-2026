package com.clouddjr.advent2026

class Day04(private val barcodes: List<String>) {
    fun solvePart1(): Int =
        barcodes.sumOf { it.minInstructions() }

    fun solvePart2(): Int =
        barcodes.joinToString("").minInstructions()

    private fun String.minInstructions(): Int =
        (1..length).first { period ->
            (0..<period).all { offset ->
               slice(offset..lastIndex step period).toSet().minus('?').size < 2
            }
        }
}
