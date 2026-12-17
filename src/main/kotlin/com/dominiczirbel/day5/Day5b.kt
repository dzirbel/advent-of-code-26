package com.dominiczirbel.day5

import com.dominiczirbel.sourceOf
import kotlinx.io.Source
import kotlinx.io.readString

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day5.txt" }
    val result = sourceOf(path).use { source -> day5b(source) }
    println(result)
}

fun day5b(source: Source): Int {
    val buttons = source.readString().split(' ').map { Day5Button(it) }

    val used = mutableSetOf<Int>()
    var frontier = setOf(0)
    while (frontier.isNotEmpty()) {
        frontier = buildSet {
            for (input in frontier) {
                for (button in buttons) {
                    val result = button.apply(input)
                    if (result < 10_000 && result !in used) {
                        add(result)
                        used.add(result)
                    }
                }
            }
        }
    }

    return used.sum()
}
