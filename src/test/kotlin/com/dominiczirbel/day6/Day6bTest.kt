package com.dominiczirbel.day6

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day6bTest {
    @Test
    fun test() {
        val case1 = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()
        val case1Alignment = mapOf(1 to (11 to 20), 2 to (10 to 22), 3 to (12 to 20))

        /*
        1  2  3  4  5
        6  7  8  9  10
        11 12 13 14 15
        16 17 18 19 20
        21 22 23 24 25
         */
        val case2 = """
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
        val case2Alignment1 = mapOf(1 to (0 to 0), 5 to (4 to 0), 21 to (0 to 4))
        val case2Alignment2 = mapOf(1 to (0 to 0), 3 to (2 to 0), 12 to (1 to 2))

        assertEquals(12 to 22, day6b(StringReader(case1), needle = 7, alignment = case1Alignment))
        assertEquals(1 to 1, day6b(StringReader(case2), needle = 7, alignment = case2Alignment1))
        assertEquals(1 to 1, day6b(StringReader(case2), needle = 7, alignment = case2Alignment2))
        assertEquals(30 to 52, Path("inputs/day6.txt").bufferedReader().use { reader -> day6b(reader) })
    }
}
