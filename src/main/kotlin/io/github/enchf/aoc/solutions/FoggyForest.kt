package io.github.enchf.aoc.solutions

import io.github.enchf.aoc.annotation.AdventProblem
import io.github.enchf.aoc.api.PartOneSolver
import io.github.enchf.aoc.api.PartTwoSolver
import io.github.enchf.aoc.utils.Grid
import io.github.enchf.aoc.utils.IO

@AdventProblem(edition = 2026, day = 3)
class FoggyForest : PartOneSolver, PartTwoSolver {
    override fun solvePartOne(input: String): String =
        countSquares(IO.toRectangularGrid(input)!!).toString()

    fun countSquares(grid: Grid): Int =
        grid
            .cellsList()
            .filter { it.value!! == "#" }
            .flatMap {
                val maxSize = minOf(grid.height() - it.position.column, grid.width() - it.position.row)
                (1..maxSize).map { size -> existSquare(grid, it.position, size) }
            }.count { it }

    fun existSquare(grid: Grid, upperLeft: Grid.Position, size: Int): Boolean =
        listOf(
            upperLeft,
            Grid.Position(upperLeft.row + size, upperLeft.column),
            Grid.Position(upperLeft.row, upperLeft.column + size),
            Grid.Position(upperLeft.row + size, upperLeft.column + size)
        ).map { grid.valueAt(it) }.all { it.isPresent &&  it.get() == "#" }

    override fun solvePartTwo(input: String): String {
        val originalGrid = IO.toRectangularGrid(input)!!
        val grids = rotations(originalGrid)
        return grids.sumOf { countSquares(it) }.toString()
    }

    fun rotations(grid: Grid): List<Grid> {
        return listOf()
    }
}
