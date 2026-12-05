package com.dominiczirbel.day2

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day2.txt" }
    val result = Path(path).bufferedReader().use { reader -> day2a(reader) }
    println(result)
}

fun day2a(reader: Reader): ULong {
    var distance = 0uL
    var byte = reader.read()
    while (byte != -1) {
        distance += when (byte.toChar()) {
            'r' -> 6u - (distance % 6u)
            'o' -> 6u - ((distance + 5u) % 6u)
            'y' -> 6u - ((distance + 4u) % 6u)
            'g' -> 6u - ((distance + 3u) % 6u)
            'b' -> 6u - ((distance + 2u) % 6u)
            'v' -> 6u - ((distance + 1u) % 6u)
            '\n' -> break
            else -> error("unexpected character: ${byte.toChar()}")
        }
        byte = reader.read()
    }
    return distance
}
