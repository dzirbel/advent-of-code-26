package com.dominiczirbel.day3

import com.dominiczirbel.readLines
import com.dominiczirbel.runDay
import kotlinx.io.Source
import kotlin.math.min

fun main(args: Array<String>) = runDay("3a", args)

fun day3a(source: Source): ULong {
    val lines = source.readLines().toList()

    val grid = Array(size = lines.size) { i ->
        BooleanArray(size = lines[i].length) { j -> lines[i][j] == '#' }
    }

    var total = 0uL

    for (i in grid.indices) {
        for (j in grid[i].indices) {
            if (!grid[i][j]) continue

            for (size in 1 until min(grid.size - i, grid[i].size - j)) {
                val topRight = grid[i][j + size]
                val bottomLeft = grid[i + size][j]
                val bottomRight = grid[i + size][j + size]

                if (topRight && bottomLeft && bottomRight) total++
            }
        }
    }

    return total
}
