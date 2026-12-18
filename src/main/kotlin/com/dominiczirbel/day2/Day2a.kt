package com.dominiczirbel.day2

import com.dominiczirbel.runDay
import kotlinx.io.Source
import kotlinx.io.readCodePointValue

fun main(args: Array<String>) = runDay("2a", args)

fun day2a(source: Source): ULong {
    var distance = 0uL
    while (!source.exhausted()) {
        distance += when (val char = Char(source.readCodePointValue())) {
            'r' -> 6u - (distance % 6u)
            'o' -> 6u - ((distance + 5u) % 6u)
            'y' -> 6u - ((distance + 4u) % 6u)
            'g' -> 6u - ((distance + 3u) % 6u)
            'b' -> 6u - ((distance + 2u) % 6u)
            'v' -> 6u - ((distance + 1u) % 6u)
            '\n' -> break
            else -> error("unexpected character: $char")
        }
    }
    return distance
}
