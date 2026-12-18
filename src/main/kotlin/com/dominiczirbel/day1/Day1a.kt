package com.dominiczirbel.day1

import com.dominiczirbel.lineSequence
import com.dominiczirbel.runDay
import kotlinx.io.Source

fun main(args: Array<String>) = runDay("1a", args)

fun day1a(source: Source): Int {
    val frequencies = mutableMapOf<Int, Int>()
    for (line in source.lineSequence()) {
        val id = line.toInt()
        frequencies.compute(id) { _, count -> (count ?: 0) + 1 }
    }

    return frequencies.asSequence()
        .sortedByDescending { [_, count] -> count }
        .take(3)
        .map { [id, _] -> id }
        .reduce { acc, id -> acc * id }
}
