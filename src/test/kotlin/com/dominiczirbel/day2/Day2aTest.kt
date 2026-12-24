package com.dominiczirbel.day2

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2aTest {

    @Test
    fun example() {
        assertEquals(16u, day2a("obbvb".asSource()))
        assertEquals(11u, day2a("roygbv".asSource()))
        assertEquals(30u, day2a("vbgyor".asSource()))
        assertEquals(35u, day2a("vvvvvv".asSource()))
    }

    @Test
    fun solution() = assertEquals(3384u, day2a(InputSource(day = 2)))

    @Test
    fun startsOnRedAndMustMove() {
        assertEquals(6uL, day2a("r".asSource()))
        assertEquals(1uL, day2a("o".asSource()))
        assertEquals(7uL, day2a("oo".asSource()))
    }

    @Test
    fun everyPairOfInstructionsMatchesAWalkAlongTheTrack() {
        val colors = "roygbv"
        val track = colors.repeat(3)
        for (first in colors) for (second in colors) {
            val program = "$first$second"
            val afterFirst = track.indexOf(first, startIndex = 1)
            val afterSecond = track.indexOf(second, startIndex = afterFirst + 1)
            assertEquals(afterSecond.toULong(), day2a(program.asSource()), program)
        }
    }

    @Test
    fun longForwardProgramMovesOneWaypointPerInstruction() {
        val program = "oygbvr".repeat(12_000)
        assertEquals(72_000uL, day2a((program + "\n").asSource()))
    }
}
