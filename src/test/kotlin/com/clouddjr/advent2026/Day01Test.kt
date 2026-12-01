package com.clouddjr.advent2026

import com.clouddjr.advent2026.Resources.resourceAsListOfInt
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Day 1")
class Day01Test {
    private val input = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent().lines().map { it.toInt() }

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        fun `Matches example`() {
            val answer = Day01(input).solvePart1()

            assertThat(answer).isEqualTo(186_276)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day01(resourceAsListOfInt("day01.txt")).solvePart1()

            assertThat(answer).isEqualTo(239_018_234)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        fun `Matches example`() {
            val answer = Day01(input).solvePart2()

            assertThat(answer).isEqualTo(193_050)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day01(resourceAsListOfInt("day01.txt")).solvePart2()

            assertThat(answer).isEqualTo(136_246_968)
        }
    }
}
