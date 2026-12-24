package com.dominiczirbel.day6

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals

class Day6aTest {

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

        assertEquals(6, day6a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(1249, day6a(InputSource(day = 6)))

    @Test
    fun fiveByFiveGrid() {
        assertEquals(13, day6a(fiveByFiveGridInput.asSource()))
    }

    @Test
    fun aWireListedInBothDirectionsIsStillOneConnection() {
        val grid = """
            1-2,4
            2-1,3,5
            3-2,6
            4-1,5,7
            5-2,4,6,8
            6-3,5,9
            7-4,8
            8-5,7,9
            9-6,8
        """.trimIndent()
        assertEquals(5, day6a(grid.asSource()))
    }

    @Test
    fun shuffledLabelsAndWireOrderPreserveThePhysicalCenter() {
        for (width in listOf(3, 5, 7, 11, 31)) {
            val random = Random(width)
            val ids = (1..width * width).shuffled(random)
            val input = wiring(width, ids).lines().shuffled(random).joinToString("\n")
            assertEquals(ids[ids.size / 2], day6a(input.asSource()), "width=$width")
        }
    }
}
