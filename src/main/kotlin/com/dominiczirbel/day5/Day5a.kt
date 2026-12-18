package com.dominiczirbel.day5

import com.dominiczirbel.runDay
import kotlinx.io.Source
import kotlinx.io.readString

fun main(args: Array<String>) = runDay("5a", args)

fun day5a(source: Source): Int {
    val buttons = source.readString().split(' ').map { Day5Button(it) }

    val used = mutableSetOf<Int>()
    var frontier = setOf(0)
    repeat(3) {
        frontier = buildSet {
            for (input in frontier) {
                for (button in buttons) {
                    val result = button.apply(input)
                    if (result !in used) {
                        add(result)
                        used += result
                    }
                }
            }
        }
    }

    return used.sum()
}
