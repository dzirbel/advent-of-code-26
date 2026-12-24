package com.dominiczirbel.day2

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2bTest {

    @Test
    fun example() {
        assertEquals(32u, day2b("rybryb".asSource()))
        assertEquals(33u, day2b("vrvbvg".asSource()))
        assertEquals(55u, day2b("groovyyoyo".asSource()))
        assertEquals(103u, day2b("roygbvroygbvroygbv".asSource()))
    }

    @Test
    fun solution() = assertEquals(5587u, day2b(InputSource(day = 2)))

    @Test
    fun skipsMissingColorsAndExhaustsDuplicatesFirst() {
        assertEquals(6uL, day2b("r".asSource()))
        assertEquals(1uL, day2b("o".asSource()))
        // From red, bbggg travels 4 + 6 + 5 + 6 + 6.
        assertEquals(27uL, day2b("gbbgg".asSource()))
    }

    @Test
    fun everyColorSubsetMatchesChoosingTheFarthestRemainingWaypoint() {
        val colors = "roygbv"
        for (mask in 1 until (1 shl colors.length)) {
            val subset = colors.filterIndexed { i, _ -> mask and (1 shl i) != 0 }
            val program = subset + subset.reversed() + subset.first()
            val remaining = program.toMutableList()
            val track = colors.repeat(program.length + 1)
            var position = 0
            while (remaining.isNotEmpty()) {
                position = remaining.maxOf { track.indexOf(it, startIndex = position + 1) }
                remaining.remove(track[position])
            }
            assertEquals(position.toULong(), day2b(program.asSource()), program)
        }
    }

    @Test
    fun longSingleColorProgramKeepsEveryOccurrence() {
        // The first violet costs five steps and every remaining violet costs six.
        assertEquals(5uL + 65_536uL * 6uL, day2b(("v".repeat(65_537) + "\n").asSource()))
    }
}
