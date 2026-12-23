package com.dominiczirbel.day6

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day6aTest {

    @Test
    fun example() {
        val case = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()

        assertEquals(6, day6a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(1249, day6a(InputSource(day = 6)))

    @Test
    fun fiveByFiveGrid() {
        /*
        1  2  3  4  5
        6  7  8  9  10
        11 12 13 14 15
        16 17 18 19 20
        21 22 23 24 25
        */
        val grid = """
            1-2,6
            2-3,7
            3-4,8
            4-5,9
            5-10
            6-7,11
            7-8,12
            8-9,13
            9-10,14
            10-15
            11-12,16
            12-13,17
            13-14,18
            14-15,19
            15-20
            16-17,21
            17-18,22
            18-19,23
            19-20
            21-22
            22-23
            23-24
            24-25
        """.trimIndent()

        assertEquals(13, day6a(grid.asSource()))
    }
}
