package com.dominiczirbel.day8

import com.dominiczirbel.readLines
import kotlinx.io.Source

data class Day8Input(
    val seed: String,
    val passwordStart: ULong,
    val passwordLength: ULong,
) {
    companion object {
        fun from(source: Source): Day8Input {
            val values = source.readLines().associate { line ->
                line.split(": ", limit = 2).let { it[0] to it[1] }
            }

            return Day8Input(
                seed = values.getValue("Seed"),
                passwordStart = values.getValue("Password start").toULong(),
                passwordLength = values.getValue("Password length").toULong(),
            )
        }
    }
}

fun day8(input: Day8Input): String {
    // steps[i] = length of the string BEFORE step i
    val steps = buildList {
        var len = input.seed.length.toULong()
        var step = 0uL
        add(len)
        while (len < input.passwordStart + input.passwordLength) {
            step++
            len += step
            add(len)
        }
    }

    fun charAt(index: ULong): Char {
        if (index < input.seed.length.toULong()) return input.seed[index.toInt()]

        val stepForIndex = steps.indexOfFirst { len -> len > index }
        val sourceIndex = (stepForIndex.toULong() - 1uL) + (steps[stepForIndex] - index - 1uL)
        return charAt(index = sourceIndex)
    }

    return buildString {
        for (index in input.passwordStart until input.passwordStart + input.passwordLength) {
            append(charAt(index - 1uL))
        }
    }
}
