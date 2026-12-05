package com.dominiczirbel.day5

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day5.txt" }
    val result = Path(path).bufferedReader().use { reader -> day5a(reader) }
    println(result)
}

fun day5a(reader: Reader): Int {
    val buttons = reader.readText().split(' ').map { Day5Button(it) }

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
