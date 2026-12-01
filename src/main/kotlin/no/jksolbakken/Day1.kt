package no.jksolbakken

fun main() {
    val input = object {}.javaClass.getResource("/Day1RealInput")
        ?.readText()?.lines()?.map{ it.toInt() } ?: throw RuntimeException("Could not load input")
    println("Part 1: ${part1(input)}")
    println("Part 2: ${part2(input)}")
}

private fun part1(input: List<Int>) =
    input.groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .reduce(Math::multiplyExact)

private fun part2(input: List<Int>) =
    input.groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .reduce(Math::multiplyExact)