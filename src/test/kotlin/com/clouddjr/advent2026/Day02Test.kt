package com.clouddjr.advent2026

import com.clouddjr.advent2026.Resources.resourceAsText
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Day 2")
class Day02Test {
    private val input = """
        rybryb
    """.trimIndent()

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {
        @Test
        fun `Matches example`() {
            val answer = Day02(input).solvePart1()

            assertThat(answer).isEqualTo(16)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day02(resourceAsText("day02.txt")).solvePart1()

            assertThat(answer).isEqualTo(3228)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {
        @Test
        fun `Matches example`() {
            val answer = Day02(input).solvePart2()

            assertThat(answer).isEqualTo(32)
        }

        @Test
        fun `Matches actual`() {
            val answer = Day02(resourceAsText("day02.txt")).solvePart2()

            assertThat(answer).isEqualTo(5443)
        }
    }
}
