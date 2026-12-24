package com.dominiczirbel.day1

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1bTest {

    @Test
    fun example() {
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

        assertEquals(193050, day1b(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(449414595, day1b(InputSource(day = 1)))

    @Test
    fun countsAllThreeSingletons() {
        assertEquals(5 * 7 * 3, day1b(tiedGroups.asSource()))
    }

    @Test
    fun oneExtraOccurrenceDisplacesAnIdInAnyOrder() {
        for (ids in listOf(closeCounts, closeCounts.reversed(), closeCounts.sorted())) {
            val input = ids.joinToString("\n")
            assertEquals(3 * 2 * 19, day1b(input.asSource()), input)
        }
    }

    @Test
    fun skipsMissingIdsAndFindsALateSingleton() {
        assertEquals(1_000_003 * 13 * 17, day1b(largeInventory.asSource()))
    }
}
