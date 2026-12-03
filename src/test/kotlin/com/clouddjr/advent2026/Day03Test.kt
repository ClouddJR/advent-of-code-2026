package com.clouddjr.advent2026

import com.clouddjr.advent2026.Resources.resourceAsListOfString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Day 3")
class Day03Test {
    private val input = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent().lines()

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        fun `Matches example`() {
            val answer = Day03(input).solvePart1()

            assertThat(answer).isEqualTo(5)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day03(resourceAsListOfString("day03.txt")).solvePart1()

            assertThat(answer).isEqualTo(277)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        fun `Matches example`() {
            val answer = Day03(input).solvePart2()

            assertThat(answer).isEqualTo(6)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day03(resourceAsListOfString("day03.txt")).solvePart2()

            assertThat(answer).isEqualTo(1103)
        }
    }
}
