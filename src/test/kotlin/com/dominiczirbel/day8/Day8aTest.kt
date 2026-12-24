package com.dominiczirbel.day8

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day8aTest {

    @Test
    fun example() {
        val case = """
            Seed: abcde
            Password start: 60
            Password length: 8
        """.trimIndent()
        assertEquals("dceacbed", day8a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals("qvbdtwnjwqjdtwqv", day8a(InputSource(day = 8)))

    @Test
    fun passwordWithinSeed() {
        val case = """
            Seed: abcde
            Password start: 1
            Password length: 5
        """.trimIndent()
        assertEquals("abcde", day8a(case.asSource()))
    }

    @Test
    fun passwordAfterSeed() {
        val case1 = """
            Seed: abcde
            Password start: 6
            Password length: 1
        """.trimIndent()
        assertEquals("a", day8a(case1.asSource()))

        val case2 = """
            Seed: abcde
            Password start: 7
            Password length: 2
        """.trimIndent()
        assertEquals("cb", day8a(case2.asSource()))
    }

    @Test
    fun lastSeedLetterAndFirstThreeReversedBlocks() {
        // xy | x | xy | yxx
        assertEquals("yxxyyxx", day8a(passwordInput("xy", start = 2, length = 7)))
    }

    @Test
    fun windowsAcrossBlockBoundariesMatchLiteralExpansion() {
        for (seed in listOf("ab", "pepper", "abcdefghijk")) {
            val text = StringBuilder(seed)
            for (step in 1..50) {
                val boundary = text.length
                text.append(text.substring(step - 1, 2 * step - 1).reversed())

                // Include the last old character, then every character appended at this step.
                val actual = day8a(passwordInput(seed, start = boundary.toLong(), length = step + 1))
                assertEquals(text.substring(boundary - 1), actual, "seed=$seed, step=$step")
            }
        }
    }

    @Test
    fun crossesABlockBoundaryBeyondUnsignedIntRange() {
        // Step 100,000 ends at 10 + 100,000 * 100,001 / 2. Read four letters on either side.
        assertEquals("feijacbe", day8a(passwordInput("abcdefghij", start = 5_000_050_007L, length = 8)))
    }
}
