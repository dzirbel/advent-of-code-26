package com.dominiczirbel.day6

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day6.txt" }
    val result = Path(path).bufferedReader().use { reader -> day6b(reader) }
    println(result)
}

fun day6b(
    reader: Reader,
    needle: Int = 2026,
    alignment: Map<Int, Pair<Int, Int>> = mapOf(1 to (47 to 30), 2 to (29 to 59), 3 to (56 to 35)),
): Pair<Int, Int> {
    val grid = reader.parseDay6Grid()

    val candidates = alignment.entries
        .map { (node, point) -> point.chessboardBall(distance = grid.bfs(node, needle)) }
        .intersection()

    check(candidates.size == 1) { "could not determine needle location; candidates: $candidates" }
    return candidates.single()
}

private fun Day6Grid.bfs(a: Int, b: Int): Int {
    val seen = mutableSetOf<Int>()
    var frontier = setOf(a)
    var distance = 1
    while (frontier.isNotEmpty()) {
        val next = mutableSetOf<Int>()
        for (node in frontier) {
            for (neighbor in chessboardNeighbors(node)) {
                if (neighbor == b) return distance
                if (neighbor !in seen) {
                    next += neighbor
                }
            }
        }

        seen.addAll(frontier)
        frontier = next

        distance++
    }

    error("$b not found from $a")
}

private fun <T> Collection<Collection<T>>.intersection(): Collection<T> {
    var intersection: MutableSet<T>? = null
    for (value in this) {
        if (intersection == null) intersection = value.toMutableSet() else intersection.retainAll(value)
    }
    return intersection.orEmpty()
}
