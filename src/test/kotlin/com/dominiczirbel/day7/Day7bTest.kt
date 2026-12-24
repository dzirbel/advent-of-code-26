package com.dominiczirbel.day7

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day7bTest {

    @Test
    fun example() {
        assertEquals(Day7Location(x = 123, y = 456), day7b("X is at 123,456".asSource()))
    }

    @Test
    fun solution() = assertEquals(Day7Location(x = 11719, y = 14667), day7b(InputSource(day = 7)))

    @Test
    fun shovelInstructionsWithXAsTarget() {
        val case = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            X is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent()

        assertEquals(Day7Location(x = 10185, y = 13797), day7b(case.asSource()))
    }

    @Test
    fun selectsXAmongSimilarNames() {
        val input = "XX is at 1,2\nX is at -3,0\nSHOVEL is at 4,5"
        assertEquals(Day7Location(-3, 0), day7b(input.asSource()))
    }

    @Test
    fun recoversAnEndpointFromAnOffsetAndAKnownMidpoint() {
        val input = """
            MID is at 21,6
            MID is between LEFT and RIGHT
            LEFT is at 7,19
            RIGHT is +5,-9 from X
        """.trimIndent()
        // RIGHT = 2 * MID - LEFT = (35, -7).
        assertEquals(Day7Location(30, 2), day7b(input.asSource()))
    }

    @Test
    fun theTargetCanBeUniqueWhileItsEndpointsRemainUnknown() {
        val input = """
            X is between A and B
            CENTER is between B and A
            CENTER is at 8,13
            OTHER is +1,-2 from MISSING
        """.trimIndent()
        assertEquals(Day7Location(8, 13), day7b(input.asSource()))
    }

    @Test
    fun simultaneousMidpointsDivideALineIntoEqualStepsInEitherInputOrder() {
        // Every point lies halfway between its neighbors. The 20 steps are all (+3, -5).
        val points = ('A'..'U').map { if (it == 'H') "X" else it.toString() }
        val lines = buildList {
            add("A is at 10,90")
            for (i in 1 until points.lastIndex) {
                add("${points[i]} is between ${points[i - 1]} and ${points[i + 1]}")
            }
            add("U is at 70,-10")
        }
        for (order in listOf(lines, lines.reversed())) {
            val input = order.joinToString("\n")
            assertEquals(Day7Location(31, 55), day7b(input.asSource()), input)
        }
    }
}
