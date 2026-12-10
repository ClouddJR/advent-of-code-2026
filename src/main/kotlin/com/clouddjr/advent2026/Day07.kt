package com.clouddjr.advent2026

import kotlin.math.roundToInt

class Day07(input: List<String>) {
    private val rows = input.map(Row::from)

    fun solvePart1(): String =
        locationOf("SHOVEL")

    fun solvePart2(): String =
        locationOf("X")

    private fun locationOf(name: String): String {
        val rowByPivot = mutableMapOf<String, Row>()

        for (row in rows) {
            val pivot = row.coeffs.keys.first { row.coeffs.getValue(it) != 0.0 }
            rowByPivot[pivot] = row

            val divisor = row.coeffs.getValue(pivot)
            row.divideBy(divisor)

            for (otherRow in rows) {
                if (otherRow === row || pivot !in otherRow.coeffs) continue

                val factor = otherRow.coeffs.getValue(pivot)
                otherRow.subtract(row, factor)
            }
        }

        val row = rowByPivot[name]
        check(row?.coeffs?.count { it.value != 0.0 } == 1) { "Location of $name is not determined" }

        return row.let { "${it.rhsX.roundToInt()},${it.rhsY.roundToInt()}" }
    }

    private class Row(
        val coeffs: MutableMap<String, Double>,
        var rhsX: Double,
        var rhsY: Double
    ) {
        fun divideBy(divisor: Double) {
            coeffs.replaceAll { _, coeff -> coeff / divisor }
            rhsX /= divisor
            rhsY /= divisor
        }

        fun subtract(other: Row, factor: Double) {
            other.coeffs.forEach { (name, coeff) ->
                coeffs[name] = (coeffs[name] ?: 0.0) - factor * coeff
            }
            rhsX -= factor * other.rhsX
            rhsY -= factor * other.rhsY
        }

        companion object {
            fun from(line: String): Row {
                val name = line.substringBefore(" is")
                val instr = line.substringAfter("is ")

                return when {
                    "at" in instr -> {
                        val (x, y) = instr.substringAfter("at ").split(',').map { it.toDouble() }
                        Row(coeffs = mutableMapOf(name to 1.0), rhsX = x, rhsY = y)
                    }
                    "between" in instr -> {
                        val (first, second) = instr.substringAfter("between ").split(" and ")
                        Row(coeffs = mutableMapOf(name to 2.0, first to -1.0, second to -1.0), rhsX = 0.0, rhsY = 0.0)
                    }
                    "from" in instr -> {
                        val (x, y) = instr.substringBefore(" from").split(',').map { it.toDouble() }
                        val anchor = instr.substringAfter("from ")
                        Row(coeffs = mutableMapOf(name to 1.0, anchor to -1.0), rhsX = x, rhsY = y)
                    }
                    else -> error("Unsupported instruction: $line")
                }
            }
        }
    }
}
