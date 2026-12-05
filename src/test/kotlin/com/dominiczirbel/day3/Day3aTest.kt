package com.dominiczirbel.day3

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3aTest {
    @Test
    fun test() {
        val case1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()

        val case2 = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()

        assertEquals(1u, day3a(StringReader(case1)))
        assertEquals(30u, day3a(StringReader(case2)))

        assertEquals(382u, Path("inputs/day3.txt").bufferedReader().use { reader -> day3a(reader) })
    }
}
