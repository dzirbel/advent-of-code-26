package com.dominiczirbel.day3

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(1u, day3a(sourceOfText(case1)))
        assertEquals(30u, day3a(sourceOfText(case2)))

        assertEquals(382u, sourceOf("inputs/day3.txt").use { source -> day3a(source) })
    }
}
