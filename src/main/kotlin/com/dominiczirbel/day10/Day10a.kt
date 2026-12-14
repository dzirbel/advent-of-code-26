package com.dominiczirbel.day10

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day10.txt" }
    val result = Path(path).bufferedReader().use { reader -> day10a(reader) }
    println(result)
}

fun day10a(reader: Reader): ULong {
    val regions: List<List<CharArray>> = buildList {
        reader.useLines { lines ->
            val region = mutableListOf<CharArray>()
            for (line in lines) {
                if (line.isEmpty()) {
                    add(region.toList())
                    region.clear()
                } else {
                    region += line.toCharArray()
                }
            }
            add(region.toList())
        }
    }

    return regions.fold(1uL) { acc, region ->
        var total = 0uL
        for ((r, row) in region.withIndex()) {
            for ((c, char) in row.withIndex()) {
                if (char == '@') total += bfs(start = r to c, goal = 'S', region = region)
            }
        }

        acc * total
    }
}

private fun bfs(start: Pair<Int, Int>, goal: Char, region: List<CharArray>): ULong {
    var steps = 0uL
    val frontier = mutableSetOf(start)
    val seen = mutableSetOf<Pair<Int, Int>>()

    fun visit(row: Int, col: Int): Pair<Int, Int>? {
        val pair = Pair(row, col)
        if (pair in seen) return null
        if (region[row][col] == '#') return null
        return pair
    }

    while (true) {
        val newFrontier = buildList {
            for ((row, col) in frontier) {
                if (region[row][col] == goal) return steps

                visit(row = row, col = col - 1)?.let { add(it) }
                visit(row = row, col = col + 1)?.let { add(it) }
                visit(row = row - 1, col = col)?.let { add(it) }
                visit(row = row + 1, col = col)?.let { add(it) }
            }
        }

        frontier.clear()
        frontier.addAll(newFrontier)

        steps++
    }
}
