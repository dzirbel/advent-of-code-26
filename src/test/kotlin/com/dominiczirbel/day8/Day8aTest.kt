package com.dominiczirbel.day8

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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
        assertEquals("abcde", day8a(sourceOfText(case1)))

        val case2 = """
            Seed: abcde
            Password start: 6
            Password length: 1
        """.trimIndent()
        assertEquals("a", day8a(sourceOfText(case2)))

        val case3 = """
            Seed: abcde
            Password start: 7
            Password length: 2
        """.trimIndent()
        assertEquals("cb", day8a(sourceOfText(case3)))

        val case4 = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("dceacbed", day8a(sourceOfText(case4)))

        assertEquals("qvbdtwnjwqjdtwqv", sourceOf("inputs/day8.txt").use { source -> day8a(source) })
    }
}
