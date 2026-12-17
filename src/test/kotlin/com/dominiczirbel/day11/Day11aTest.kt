package com.dominiczirbel.day11

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day11aTest {
    @Test
    fun test() {
        val case = """
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
        """.trimIndent()

        assertEquals(3545L, day11a(sourceOfText(case)))
        assertEquals(70726476L, sourceOf("inputs/day11.txt").use { source -> day11a(source) })
    }
}
