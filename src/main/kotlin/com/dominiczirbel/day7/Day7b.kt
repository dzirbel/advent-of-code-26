package com.dominiczirbel.day7

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.math.roundToInt

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day7.txt" }
    val result = Path(path).bufferedReader().use { reader -> day7b(reader) }
    println(result)
}

fun day7b(reader: Reader): Day7Location {
    val instructions = reader.readLines().map { line -> Day7Instruction.from(line) }
    val variables = instructions.flatMap { instruction ->
        when (instruction) {
            is Day7Instruction.Location -> listOf(instruction.id)
            is Day7Instruction.Offset -> listOf(instruction.id, instruction.ref)
            is Day7Instruction.Between -> listOf(instruction.id, instruction.ref1, instruction.ref2)
        }
    }

    val xIndex = variables.size
    val yIndex = variables.size + 1
    val array = Array(instructions.size) { i ->
        val row = IntArray(variables.size + 2)

        when (val instruction = instructions[i]) {
            // id = location
            is Day7Instruction.Location -> {
                row[variables.indexOf(instruction.id)] = 1
                row[xIndex] = instruction.location.x
                row[yIndex] = instruction.location.y
            }

            // id = ref + offset -> id - ref = offset
            is Day7Instruction.Offset -> {
                row[variables.indexOf(instruction.id)] = 1
                row[variables.indexOf(instruction.ref)] = -1
                row[xIndex] = instruction.offset.x
                row[yIndex] = instruction.offset.y
            }

            // id = (ref1 + ref2) / 2 -> 2id - ref1 - ref2 = 0
            is Day7Instruction.Between -> {
                row[variables.indexOf(instruction.id)] = 2
                row[variables.indexOf(instruction.ref1)] = -1
                row[variables.indexOf(instruction.ref2)] = -1
            }
        }

        row
    }

    val (x, y) = array.gaussJordan(goal = variables.indexOf(Day7Id("X")), numConstants = 2)
    return Day7Location(x = x.roundToInt(), y = y.roundToInt())
}

/**
 * Runs Gauss-Jordan elimination on this [Array] to solve for the variable in the [goal] column; the last [numConstants]
 * values in each row are the constants.
 */
private fun Array<IntArray>.gaussJordan(goal: Int, numConstants: Int): List<Double> {
    val cols = this[0].size - numConstants
    check(all { row -> row.size == cols + numConstants })

    val matrix = Array(size) { i ->
        DoubleArray(cols + numConstants) { j -> this[i][j].toDouble() }
    }

    var currentRow = 0
    for (col in 0 until cols) {
        // find a row at or below currentRow with a non-zero value for the column's coefficient; skip if none exists
        val pivot = (currentRow until matrix.size).firstOrNull { row -> matrix[row][col] != 0.0 } ?: continue

        // swap the pivot to the currentRow index
        matrix.swap(a = currentRow, b = pivot)

        // normalize the row to have a coefficient of 1 at the column
        val coefficient = matrix[currentRow][col]
        check(coefficient != 0.0)
        if (coefficient != 1.0) {
            for (c in matrix[currentRow].indices) {
                matrix[currentRow][c] = if (c == col) 1.0 else matrix[currentRow][c] / coefficient
            }
        }

        // for all other rows zero out the column by subtracting a multiple of the current row
        for (otherRow in indices) {
            if (otherRow == currentRow) continue
            val coefficient = matrix[otherRow][col]
            if (coefficient == 0.0) continue
            for (c in 0 until cols + numConstants) {
                matrix[otherRow][c] -= coefficient * matrix[currentRow][c]
            }
        }

        currentRow++
    }

    val solutionRow = matrix.indexOfFirst { row ->
        // check all coefficients in the row are 0 except a 1 at the goal column
        (0 until cols).all { col -> row[col] == if (col == goal) 1.0 else 0.0 }
    }
    check(solutionRow != -1) { "could not solve for variable $goal" }
    return matrix[solutionRow].takeLast(numConstants)
}

private fun <T> Array<T>.swap(a: Int, b: Int) {
    val temp = this[a]
    this[a] = this[b]
    this[b] = temp
}
