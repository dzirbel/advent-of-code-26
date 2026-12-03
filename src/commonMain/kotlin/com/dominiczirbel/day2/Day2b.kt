package com.dominiczirbel.day2

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day2.txt" }
    val result = Path(path).bufferedReader().use { reader -> day2b(reader) }
    println(result)
}

fun day2b(reader: Reader): ULong {
    val counts = IntArray(size = 6)
    var byte = reader.read()
    while (byte != -1) {
        when (byte.toChar()) {
            'r' -> counts[0]++
            'o' -> counts[5]++
            'y' -> counts[4]++
            'g' -> counts[3]++
            'b' -> counts[2]++
            'v' -> counts[1]++
            '\n' -> break
            else -> error("unexpected character: ${byte.toChar()}")
        }
        byte = reader.read()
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
