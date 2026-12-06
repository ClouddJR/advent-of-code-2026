package com.clouddjr.advent2026

import com.clouddjr.advent2026.utils.Point2D

class Day06(input: List<String>) {
    private val graph = input
        .flatMap { line ->
            val ids = line.split("-", ",").map { it.toInt() }
            ids.drop(1).flatMap { listOf(ids[0] to it, it to ids[0]) }
        }
        .groupBy({ it.first }, { it.second })

    fun solvePart1(): Int =
        createInitialGrid().centerId

    fun solvePart2(goal: Int, coordinates: Map<Int, Point2D>): String {
        val positions = createInitialGrid().positions

        val orientations = listOf<(Point2D) -> Point2D>(
            { (x, y) -> Point2D(x, y) }, { (x, y) -> Point2D(y, x) },
            { (x, y) -> Point2D(-x, y) }, { (x, y) -> Point2D(y, -x) },
            { (x, y) -> Point2D(x, -y) }, { (x, y) -> Point2D(-y, x) },
            { (x, y) -> Point2D(-x, -y) }, { (x, y) -> Point2D(-y, -x) },
        )

        val (anchor, target) = coordinates.entries.first()
        return orientations
            .firstNotNullOf { orient ->
                val shift = target - orient(positions.getValue(anchor))
                val placed = positions.mapValues { orient(it.value) + shift }
                placed.takeIf { coordinates.all { (node, pos) -> placed[node] == pos } }
            }
            .getValue(goal).let { "${it.y},${it.x}" }
    }

    private fun createInitialGrid(): Grid {
        val corners = graph.keys.filter { graph.getValue(it).size == 2 }

        val a = corners.first()
        val fromA = distances(a)

        val b = (corners - a).minBy { fromA.getValue(it) }
        val fromB = distances(b)

        val edge = fromA.getValue(b)

        val center = fromA.keys.single { fromA[it] == edge && fromB[it] == edge }

        val positions = graph.keys.associateWith { node ->
            val dA = fromA.getValue(node)
            val dB = fromB.getValue(node)
            Point2D((dA - dB + edge) / 2, (dA + dB - edge) / 2)
        }

        return Grid(center, positions)
    }

    private fun distances(start: Int): Map<Int, Int> {
        val dist = mutableMapOf(start to 0)
        val queue = ArrayDeque(listOf(start))

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            graph.getValue(current).forEach { next ->
                if (next !in dist) {
                    dist[next] = dist.getValue(current) + 1
                    queue.addLast(next)
                }
            }
        }

        return dist
    }

    private data class Grid(
        val centerId: Int,
        val positions: Map<Int, Point2D>
    )
}
