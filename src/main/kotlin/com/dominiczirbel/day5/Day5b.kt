package com.dominiczirbel.day5

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day5.txt" }
    val result = Path(path).bufferedReader().use { reader -> day5b(reader) }
    println(result)
}

fun day5b(reader: Reader): Int {
    val buttons = reader.readText().split(' ').map { Day5Button.from(it) }

    val used = mutableSetOf<Int>()
    val frontier = mutableSetOf(0)

    while (frontier.isNotEmpty()) {
        val next = buildSet {
            for (input in frontier) {
                for (button in buttons) {
                    button.apply(input)
                        .takeIf { it < 10_000 && it !in used }
                        ?.let { add(it) }
                }
            }
        }

        frontier.clear()
        frontier += next
        used += next
    }

    return used.sum()
}
