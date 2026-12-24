package com.dominiczirbel.day8

import com.dominiczirbel.InputSource
import com.dominiczirbel.SlowTest
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

@Category(SlowTest::class)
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

    @Test
    fun firstPositionAfterOffset() {
        assertEquals("i", day8b(passwordInput("abcdefghijklmno", start = 1, length = 1)))
    }

    @Test
    fun offsetStraddlesTwoReversedBlocks() {
        // With N = 14,142,136 the shifted start is three before the end of step N.
        // In a literally expanded prefix, positions N+3 down to N give "asth",
        // then 2N+1 down to 2N-2 give "hggi" for the start of step N+1.
        assertEquals("asthhggi", day8b(passwordInput("starlight", start = 12_392_322, length = 8)))
    }

    @Test
    fun startItselfNeedsMoreThan32Bits() {
        assertEquals("aabaabbaa", day8b(passwordInput("ab", start = 4_294_967_297L, length = 9)))
    }
}
