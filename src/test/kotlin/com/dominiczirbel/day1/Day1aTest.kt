package com.dominiczirbel.day1

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1aTest {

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

        assertEquals(186276, day1a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(369234600, day1a(InputSource(day = 1)))

    @Test
    fun countsEachTiedLeaderOnce() {
        assertEquals(61 * 2 * 13, day1a(tiedGroups.asSource()))
    }

    @Test
    fun oneExtraOccurrenceDecidesThirdPlaceInAnyOrder() {
        for (ids in listOf(closeCounts, closeCounts.reversed(), closeCounts.sorted())) {
            val input = ids.joinToString("\n")
            assertEquals(7 * 13 * 17, day1a(input.asSource()), input)
        }
    }

    @Test
    fun handlesSparseIdsAndCountsBeyondOneByte() {
        assertEquals(5 * 100_003 * 11, day1a(largeInventory.asSource()))
    }
}
