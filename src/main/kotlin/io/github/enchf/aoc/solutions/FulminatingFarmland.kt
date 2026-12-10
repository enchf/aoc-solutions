package io.github.enchf.aoc.solutions

import io.github.enchf.aoc.annotation.AdventProblem
import io.github.enchf.aoc.api.PartOneSolver
import io.github.enchf.aoc.api.PartTwoSolver

@AdventProblem(edition = 2026, day = 2)
class FulminatingFarmland : PartOneSolver, PartTwoSolver {
    val total = 6
    val colors = mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6)

    fun distanceTo(source: Char, target: Char): Int {
        val start = colors[source]!!
        val end = colors[target]!!
        return if (start >= end) (total - start) + end else end - start
    }

    override fun solvePartOne(input: String): String {
        val start = Pair(0, 'r')
        return input.trim()
            .fold(start) { acc, nextChar ->
                Pair(acc.first + distanceTo(acc.second, nextChar), nextChar) }
            .first
            .toString()
    }

    override fun solvePartTwo(input: String): String {
        val timesEach = input.trim().groupBy { it }.mapValues { it.value.size }
        val rearranged = "r" + rearrange('r', timesEach.keys.minus('r'))
        return solvePartOne(rearranged.map { it.toString().repeat(timesEach[it] ?: 0) }.joinToString(""))
    }

    fun rearrange(current: Char, remaining: Set<Char>): List<Char> {
        if (remaining.isEmpty()) return listOf()
        val next = remaining.maxBy { distanceTo(current, it) }
        return listOf(next) + rearrange(next, remaining.minus(next))
    }
}
