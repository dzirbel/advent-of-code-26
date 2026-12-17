package com.dominiczirbel.day1

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1bTest {
    @Test
    fun test() {
        val case = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
        """.trimIndent()

        assertEquals(193050, day1b(StringReader(case)))
        assertEquals(449414595, Path("inputs/day1.txt").bufferedReader().use { day1b(it) })
    }
}
