package com.dominiczirbel.day6

import java.io.Reader
import kotlin.math.roundToInt
import kotlin.math.sqrt

typealias Day6Grid = Map<Int, Set<Int>>

fun Reader.parseDay6Grid(): Day6Grid {
    return buildMap<Int, MutableSet<Int>> {
        useLines { lines ->
            for (line in lines) {
                val (head, tail) = line.split('-')
                val base = head.toInt()
                for (neighborString in tail.split(',')) {
                    val neighbor = neighborString.toInt()
                    getOrPut(base) { mutableSetOf() }.add(neighbor)
                    getOrPut(neighbor) { mutableSetOf() }.add(base)
                }
            }
        }
    }
}

val Day6Grid.width: Int
    get() = sqrt(size.toFloat()).roundToInt().also { check(it * it == size) }

fun Day6Grid.manhattanNeighbors(node: Int) = getValue(node)

fun Day6Grid.chessboardNeighbors(node: Int): Set<Int> {
    val manhattanNeighbors = manhattanNeighbors(node)
    val neighbors = manhattanNeighbors.toMutableSet()
    val seen = mutableSetOf<Int>()
    for (neighbor in manhattanNeighbors) {
        for (b in manhattanNeighbors(neighbor)) {
            if (b == node) continue
            if (!seen.add(b)) neighbors.add(b)
        }
    }

    return neighbors
}
