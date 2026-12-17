package com.dominiczirbel.day8

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day8bTest {
    @Test
    fun test() {
        val case1 = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("edebcaac", day8b(sourceOfText(case1)))

        assertEquals("vbwtwnjvbdtqwnjv", sourceOf("inputs/day8.txt").use { source -> day8b(source) })
    }
}
