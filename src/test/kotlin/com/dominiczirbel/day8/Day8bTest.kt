package com.dominiczirbel.day8

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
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
        assertEquals("edebcaac", day8b(case1.asSource()))

        assertEquals("vbwtwnjvbdtqwnjv", day8b(InputSource(day = 8)))
    }
}
