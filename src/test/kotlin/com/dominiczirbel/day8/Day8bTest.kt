package com.dominiczirbel.day8

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day8bTest {

    @Test
    fun example() {
        val case = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("edebcaac", day8b(case.asSource()))
    }

    @Test
    fun solution() = assertEquals("vbwtwnjvbdtqwnjv", day8b(InputSource(day = 8)))
}
