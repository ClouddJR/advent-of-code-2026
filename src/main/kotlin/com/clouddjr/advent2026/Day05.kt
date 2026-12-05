package com.clouddjr.advent2026

class Day05(input: String) {
    private val buttons = input.split(" ").map { parseButton(it.trim('[', ']')) }

    fun solvePart1(): Int =
        sumOfReachable(maxPresses = 3)

    fun solvePart2(): Int =
        sumOfReachable(maxValue = 9999)

    private fun sumOfReachable(maxPresses: Int = Int.MAX_VALUE, maxValue: Int = Int.MAX_VALUE): Int {
        var todo = listOf(0)
        val seen = mutableSetOf(0)
        var presses = 0

        while (presses < maxPresses && todo.isNotEmpty()) {
            todo = todo
                .flatMap { display -> buttons.map { press -> press(display) } }
                .filter { it <= maxValue && seen.add(it) }
            presses++
        }

        return seen.sum()
    }

    private fun parseButton(label: String): (Int) -> Int =
        when {
            '*' in label -> { n -> n * label[1].digitToInt() }
            '/' in label -> { n -> n / label[1].digitToInt() }
            '>' in label -> { n -> n.toString().replace(label[0], label[3]).toInt() }
            'o' in label -> { n -> n.toString(8).toInt() }
            'b' in label -> { n -> n / 10 }
            else -> { n -> n * 10 + label.toInt() }
        }
}
