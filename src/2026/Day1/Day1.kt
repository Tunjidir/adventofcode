package `2026`.Day1

import readInput

fun main() {

    fun parseInput(input: List<String>) = input.map { it.toInt() }.groupingBy { it }.eachCount()

    fun part1(input: List<String>): Int {
        val mp = parseInput(input)
        val t3 = mp.entries.sortedByDescending { it.value }.take(3).map { it.key }
        val (a, b, c) = t3
        return a * b * c
    }

    fun part2(input: List<String>): Int {
        val mp = parseInput(input)
        val t3 = mp.entries.sortedByDescending { it.value }.takeLast(3).map { it.key }
        val (a, b, c) = t3
        return a * b * c
    }

    val input = readInput("2026/Day1/input.txt")
    println("Part 1: ${part1(input)}")
    println("Part 2: ${part2(input)}")
}
