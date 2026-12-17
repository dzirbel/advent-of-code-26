package com.dominiczirbel.day1

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(193050, day1b(sourceOfText(case)))
        assertEquals(449414595, sourceOf("inputs/day1.txt").use { day1b(it) })
    }
}
