package com.dominiczirbel.day2

import com.dominiczirbel.sourceOf
import kotlinx.io.Source
import kotlinx.io.readCodePointValue

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day2.txt" }
    val result = sourceOf(path).use { source -> day2b(source) }
    println(result)
}

fun day2b(source: Source): ULong {
    val counts = IntArray(size = 6)
    while (!source.exhausted()) {
        when (val char = Char(source.readCodePointValue())) {
            'r' -> counts[0]++
            'o' -> counts[5]++
            'y' -> counts[4]++
            'g' -> counts[3]++
            'b' -> counts[2]++
            'v' -> counts[1]++
            '\n' -> break
            else -> error("unexpected character: $char")
        }
    }

    // always order r...r -> v...v -> b...b -> ... -> o...o
    var lastColor = 0
    var distance = 0uL
    for (color in 0 until 6) {
        val count = counts[color]
        if (count == 0) continue

        val firstDist = 6 - (color - lastColor)
        distance += firstDist.toULong() + ((count - 1).toULong() * 6uL)
        lastColor = color
    }

    return distance
}
