package io.github.enchf.aoc.solutions

import io.github.enchf.aoc.annotation.AdventProblem
import io.github.enchf.aoc.api.PartOneSolver
import io.github.enchf.aoc.api.PartTwoSolver
import io.github.enchf.aoc.utils.IO
import kotlin.times
import kotlin.toString

@AdventProblem(edition = 2026, day = 1)
class DustyShed : PartOneSolver, PartTwoSolver {
    override fun solvePartOne(input: String): String =
        topThreeBy(input) { -it.value }

    override fun solvePartTwo(input: String): String =
        topThreeBy(input) { it.value }

    fun topThreeBy(input: String, comparator: (Map.Entry<Long, Int>) -> Int): String =
        IO.lines(input)!!
            .map { it.toLong() }
            .groupBy { it }
            .mapValues { it.value.count() }
            .asSequence()
            .sortedBy(comparator)
            .take(3)
            .map { it.key }
            .reduce { a, b -> a * b }
            .toString()
}
