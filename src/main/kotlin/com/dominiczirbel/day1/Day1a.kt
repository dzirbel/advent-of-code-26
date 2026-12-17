package com.dominiczirbel.day1

import com.dominiczirbel.lineSequence
import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day1.txt" }
    val result = sourceOf(path).use { source -> day1a(source) }
    println(result)
}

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
