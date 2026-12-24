package com.dominiczirbel.day6

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day6bTest {

    @Test
    fun example() {
        val case = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
        """.trimIndent()
        val alignment = mapOf(1 to (11 to 20), 2 to (10 to 22), 3 to (12 to 20))

        assertEquals(12 to 22, day6b(case.asSource(), needle = 7, alignment = alignment))
    }

    @Test
    fun solution() = assertEquals(30 to 52, day6b(InputSource(day = 6)))

    @Test
    fun fiveByFiveGrid() {
        val alignment1 = mapOf(1 to (0 to 0), 5 to (4 to 0), 21 to (0 to 4))
        val alignment2 = mapOf(1 to (0 to 0), 3 to (2 to 0), 12 to (1 to 2))

        assertEquals(1 to 1, day6b(fiveByFiveGridInput.asSource(), needle = 7, alignment = alignment1))
        assertEquals(1 to 1, day6b(fiveByFiveGridInput.asSource(), needle = 7, alignment = alignment2))
    }

    @Test
    fun locatesEdgeCornerAndInteriorLightsInAllEightOrientations() {
        for (swap in listOf(false, true)) {
            for ((dx, dy) in listOf(1 to 1, 1 to -1, -1 to 1, -1 to -1)) {
                fun position(id: Int): Pair<Int, Int> {
                    val x = dx * ((id - 1) % 5)
                    val y = dy * ((id - 1) / 5)
                    return if (swap) (20 + y) to (10 + x) else (20 + x) to (10 + y)
                }

                val alignment = listOf(1, 5, 21).associateWith(::position)
                for (needle in 1..25) {
                    if (needle in alignment) continue
                    val actual = day6b(fiveByFiveGridInput.asSource(), needle, alignment)
                    assertEquals(position(needle), actual, "needle=$needle, alignment=$alignment")
                }
            }
        }
    }

    @Test
    fun defaultNeedleOnALargerRotatedGrid() {
        // In a 47x47 grid, 2026 is four columns right and 43 rows down from 1.
        val input = wiring(47, (1..47 * 47).toList())
        val alignment = mapOf(1 to (100 to 40), 47 to (100 to 86), 2163 to (54 to 40))
        assertEquals(57 to 44, day6b(input.asSource(), alignment = alignment))
    }

    @Category(KnownIssue::class)
    @Test
    fun neighboringAnchorsDetermineTheGridEvenWhenDistancesTie() {
        // These three anchors fix both axes. The solver's distance checks allow (4, y) for y in -3..3.
        val alignment = mapOf(1 to (0 to 0), 2 to (1 to 0), 6 to (0 to 1))
        assertEquals(4 to 0, day6b(fiveByFiveGridInput.asSource(), needle = 5, alignment = alignment))
    }
}
