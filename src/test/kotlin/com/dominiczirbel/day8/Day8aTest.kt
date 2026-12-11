package com.dominiczirbel.day8

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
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
        assertEquals("abcde", day8a(StringReader(case1)))

        val case2 = """
            Seed: abcde
            Password start: 6
            Password length: 1
        """.trimIndent()
        assertEquals("a", day8a(StringReader(case2)))

        val case3 = """
            Seed: abcde
            Password start: 7
            Password length: 2
        """.trimIndent()
        assertEquals("cb", day8a(StringReader(case3)))

        val case4 = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("dceacbed", day8a(StringReader(case4)))

        assertEquals("qvbdtwnjwqjdtwqv", Path("inputs/day8.txt").bufferedReader().use { reader -> day8a(reader) })
    }
}
