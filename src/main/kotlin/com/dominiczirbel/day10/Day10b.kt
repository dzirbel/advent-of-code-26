package com.dominiczirbel.day10

import java.io.Reader
import java.util.*
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day10.txt" }
    val result = Path(path).bufferedReader().use { reader -> day10b(reader) }
    println(result)
}

fun day10b(reader: Reader): ULong {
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
        val robots = buildList {
            for (row in region.indices) {
                for (col in region[row].indices) {
                    if (region[row][col] == '@') add(Location(row = row, col = col))
                }
            }
        }

        acc * aStar(robots = robots, region = region).toULong()
    }
}

private data class Location(val row: Int, val col: Int) {
    fun move(direction: Direction): Location {
        return when (direction) {
            Direction.UP -> copy(row = row - 1)
            Direction.DOWN -> copy(row = row + 1)
            Direction.RIGHT -> copy(col = col + 1)
            Direction.LEFT -> copy(col = col - 1)
        }
    }

    override fun toString() = "$row,$col"
}

private enum class Direction { UP, DOWN, RIGHT, LEFT }

private fun aStar(region: List<CharArray>, robots: List<Location>): Int {
    val costs = findCosts(region)
    fun h(locations: List<Location>) = locations.maxOf { costs[it.row][it.col] }

    val g = mutableMapOf(robots to 0)
    val f = mutableMapOf(robots to h(robots))

    val frontier = PriorityQueue<List<Location>>(Comparator.comparing { f.getValue(it) })
    frontier.add(robots)

    while (frontier.isNotEmpty()) {
        val current = frontier.remove()
        val gCurrent = g.getValue(current)

        if (h(current) == 0) return gCurrent

        for (direction in Direction.entries) {
            val neighbor = current.map { location ->
                location.move(direction).takeIf { costs[it.row][it.col] >= 0 } ?: location
            }
            if (neighbor == current) continue

            if (gCurrent + 1 < g.getOrDefault(neighbor, Int.MAX_VALUE)) {
                g[neighbor] = gCurrent + 1
                f[neighbor] = gCurrent + 1 + h(neighbor)

                frontier.remove(neighbor)
                frontier.add(neighbor)
            }
        }
    }

    error("search failed")
}

// distance from the nearest shelter, 0 at the shelter and -1 if unreachable
private fun findCosts(region: List<CharArray>): Array<IntArray> {
    val costs = Array(region.size) { row ->
        IntArray(region[row].size) { -1 }
    }

    val frontier = buildList {
        for (row in region.indices) {
            for (col in region[row].indices) {
                if (region[row][col] == 'S') add(Location(row, col))
            }
        }
    }.toMutableList()
    var cost = 0

    fun visit(row: Int, col: Int): Location? {
        if (costs[row][col] >= 0) return null
        if (region[row][col] == '#') return null
        return Location(row = row, col = col)
    }

    while (frontier.isNotEmpty()) {
        val newFrontier = buildList {
            for ((row, col) in frontier) {
                costs[row][col] = cost

                visit(row = row, col = col - 1)?.let { add(it) }
                visit(row = row, col = col + 1)?.let { add(it) }
                visit(row = row - 1, col = col)?.let { add(it) }
                visit(row = row + 1, col = col)?.let { add(it) }
            }
        }

        frontier.clear()
        frontier.addAll(newFrontier)

        cost++
    }

    return costs
}
