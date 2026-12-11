package com.dominiczirbel.day8

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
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
        assertEquals("edebcaac", day8b(StringReader(case1)))

        assertEquals("vbwtwnjvbdtqwnjv", Path("inputs/day8.txt").bufferedReader().use { reader -> day8b(reader) })
    }
}
