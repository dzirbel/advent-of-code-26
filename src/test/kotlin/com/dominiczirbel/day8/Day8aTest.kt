package com.dominiczirbel.day8

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day8aTest {
    @Test
    fun test() {
        val case1 = """
            Seed: abcde
            Password start: 1
            Password length: 5
        """.trimIndent()
        assertEquals("abcde", day8a(case1.asSource()))

        val case2 = """
            Seed: abcde
            Password start: 6
            Password length: 1
        """.trimIndent()
        assertEquals("a", day8a(case2.asSource()))

        val case3 = """
            Seed: abcde
            Password start: 7
            Password length: 2
        """.trimIndent()
        assertEquals("cb", day8a(case3.asSource()))

        val case4 = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("dceacbed", day8a(case4.asSource()))

        assertEquals("qvbdtwnjwqjdtwqv", day8a(InputSource(day = 8)))
    }
}
