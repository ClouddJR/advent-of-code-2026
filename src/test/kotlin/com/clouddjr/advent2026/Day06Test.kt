package com.clouddjr.advent2026

import com.clouddjr.advent2026.Resources.resourceAsListOfString
import com.clouddjr.advent2026.utils.Point2D
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Day 6")
class Day06Test {
    private val input = """
        7-8
        6-9,8
        1-4,6
        5-7,6,2
        9-2,4
        3-1
        8-3
    """.trimIndent().lines()

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        fun `Matches example`() {
            val answer = Day06(input).solvePart1()

            assertThat(answer).isEqualTo(6)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day06(resourceAsListOfString("day06.txt")).solvePart1()

            assertThat(answer).isEqualTo(1487)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        fun `Matches example`() {
            val answer = Day06(input).solvePart2(
                goal = 7,
                coordinates = mapOf(
                    1 to Point2D(20, 11),
                    2 to Point2D(22, 10),
                    3 to Point2D(20, 12)
                )
            )

            assertThat(answer).isEqualTo("12,22")
        }

        @Test
        fun `Matches actual`() {
            val answer = Day06(resourceAsListOfString("day06.txt")).solvePart2(
                goal = 2026,
                coordinates = mapOf(
                    1 to Point2D(30, 47),
                    2 to Point2D(59, 29),
                    3 to Point2D(35, 56)
                )
            )

            assertThat(answer).isEqualTo("42,55")
        }
    }
}
