package io.github.enchf.aoc.solutions

import io.github.enchf.aoc.annotation.AdventProblem
import io.github.enchf.aoc.api.PartOneSolver
import io.github.enchf.aoc.api.PartTwoSolver
import kotlin.times
import kotlin.toString

@AdventProblem(edition = 2026, day = 1)
class DustyShed : PartOneSolver, PartTwoSolver {
    override fun solvePartOne(input: String): String =
        topThreeBy(input) { -it.second }

    override fun solvePartTwo(input: String): String =
        topThreeBy(input) { it.second }

    fun topThreeBy(input: String, comparator: (Pair<Long, Int>) -> Int): String =
        input
            .trim()
            .split("\n")
            .map { it.toLong() }
            .groupBy { it }
            .mapValues { it.value.count() }
            .toList()
            .sortedBy(comparator)
            .take(3)
            .map { it.first }
            .reduce { a, b -> a * b }
            .toString()
}
