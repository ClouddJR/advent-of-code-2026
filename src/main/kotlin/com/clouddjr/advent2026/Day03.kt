package com.clouddjr.advent2026

import com.clouddjr.advent2026.utils.Point2D

class Day03(input: List<String>) {
    private val points = input.flatMapIndexed { y, row ->
        row.mapIndexedNotNull { x, c ->
            if (c == '#') Point2D(x, y) else null
        }
    }.toSet()

    fun solvePart1(): Int = points.countSquares { dy -> dy == 0 }

    fun solvePart2(): Int = points.countSquares { dy -> dy >= 0 }

    private fun Set<Point2D>.countSquares(allowDy: (Int) -> Boolean) =
        sumOf { a ->
            count { b ->
                val dx = b.x - a.x
                val dy = b.y - a.y
                dx > 0 && allowDy(dy) && Point2D(a.x - dy, a.y + dx) in points && Point2D(b.x - dy, b.y + dx) in points
            }
        }
}
