package com.dominiczirbel.day7

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day7bTest {
    @Test
    fun test() {
        val case1 = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            X is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent()

        assertEquals(Day7Location(x = 10185, y = 13797), day7b(sourceOfText(case1)))
        assertEquals(
            Day7Location(x = 11719, y = 14667),
            sourceOf("inputs/day7.txt").use { source -> day7b(source) },
        )
    }
}
