package com.dominiczirbel.day3

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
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

        assertEquals(1u, day3a(case1.asSource()))
        assertEquals(30u, day3a(case2.asSource()))

        assertEquals(382u, day3a(InputSource(day = 3)))
    }
}
