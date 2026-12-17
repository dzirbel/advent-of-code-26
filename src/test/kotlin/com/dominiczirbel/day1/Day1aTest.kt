package com.dominiczirbel.day1

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1aTest {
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

        assertEquals(186276, day1a(sourceOfText(case)))
        assertEquals(369234600, sourceOf("inputs/day1.txt").use { day1a(it) })
    }
}
