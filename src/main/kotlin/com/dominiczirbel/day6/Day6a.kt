package com.dominiczirbel.day6

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day6.txt" }
    val result = Path(path).bufferedReader().use { reader -> day6a(reader) }
    println(result)
}

fun day6a(reader: Reader): Int {
    val grid = reader.parseDay6Grid()

    val width = grid.width
    check(width % 2 == 1) // must be odd to have a perfect center

    // start at an arbitrary corner
    var node = grid.entries.first { (_, neighbors) -> neighbors.size == 2 }.key

    var previous = -1
    repeat(width / 2) {
        // find a diagonal node from the current node, which must be one that occurs twice in two jumps, ignoring
        // neighbors which are also neighbors of the previous node (i.e. those used already in the path)
        val seen = mutableSetOf<Int>()
        for (a in grid.manhattanNeighbors(node)) {
            val aNeighbors = grid.manhattanNeighbors(a)
            if (previous in aNeighbors) continue

            var done = false
            for (b in aNeighbors) {
                if (b == node) continue
                if (!seen.add(b)) {
                    previous = node
                    node = b
                    done = true
                    break
                }
            }
            if (done) break
        }
    }

    return node
}
