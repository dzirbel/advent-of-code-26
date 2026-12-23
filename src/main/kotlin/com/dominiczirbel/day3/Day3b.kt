package com.dominiczirbel.day3

import com.dominiczirbel.readLines
import com.dominiczirbel.runDay
import kotlinx.io.Source
import kotlin.math.min

fun main(args: Array<String>) = runDay("3b", args)

fun day3b(source: Source): ULong {
    val lines = source.readLines().toList()

    val grid = Array(size = lines.size) { i ->
        BooleanArray(size = lines[i].length) { j -> lines[i][j] == '#' }
    }

    var total = 0uL

    for (i in grid.indices) {
        for (j in grid[i].indices) {
            for (size in 1 until min(grid.size - i, grid[i].size - j)) {
                for (offset in 0 until size) {
                    val topLeft = grid[i][j + offset]
                    val topRight = grid[i + offset][j + size]
                    val bottomLeft = grid[i + size - offset][j]
                    val bottomRight = grid[i + size][j + size - offset]

                    if (topLeft && topRight && bottomLeft && bottomRight) total++
                }
            }
        }
    }

    return total
}
