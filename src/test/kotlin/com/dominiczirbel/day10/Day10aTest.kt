package com.dominiczirbel.day10

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10aTest {

    @Test
    fun example() {
        val region1 = """
            ###################
            #@#...#@....#@....#
            #.#.#.#.###.#.#####
            #...#.#.#.#.#.#...#
            #.#####.#.#.#.#.#.#
            #....S#...#S#...#S#
            ###################
        """.trimIndent()

        val region2 = """
            #########################
            #@..#.#@....#@..#.#@....#
            #.###.#.#####.#.#.#####.#
            #.....#.#...#.#.#.#.#...#
            #####.#.#.###.###.#.#.###
            #....S#....S#....S#....S#
            #########################
        """.trimIndent()

        val region3 = """
            #########################
            #@..#...#@....#.#@......#
            #.#.#.#.#.#####.#.#.#####
            #.#...#.#.#.....#.#.....#
            #.#######.#.###.#.#####.#
            #...#...#.#...#.#.#...#.#
            #.#.#.###.###.#.#.###.#.#
            #.#....S#.....#S#...#..S#
            #########################
        """.trimIndent()

        val allRegions = listOf(region1, region2, region3).joinToString(separator = "\n\n")

        assertEquals(28uL, day10a(region1.asSource()))
        assertEquals(36uL, day10a(region2.asSource()))
        assertEquals(48uL, day10a(region3.asSource()))
        assertEquals(48384uL, day10a(allRegions.asSource()))
    }

    @Test
    fun solution() = assertEquals(37190016000uL, day10a(InputSource(day = 10)))

    @Test
    fun adjacentShelterTakesOneInstruction() {
        assertEquals(1uL, day10a("####\n#S@#\n####".asSource()))
    }

    @Test
    fun separateInstructionsAddTheTwoTravelDistances() {
        for (near in 1..4) for (far in near + 1..7) for (extra in 0..3) {
            val region = parallelLanes(near, far, extra)
            assertEquals((near + far).toULong(), day10a(region.asSource()), "\n$region")
        }
    }

    @Test
    fun repeatedRegionsMultiplyPastTheSignedLongRange() {
        assertEquals(10_000_000_000_000_000_000uL, day10a(repeatedDetours.asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun robotsMustUseDistinctShelters() {
        // Both robots are one step from the first shelter. The right robot needs three moves to the other.
        val region = "########\n#@S@..S#\n########"
        assertEquals(4uL, day10a(region.asSource()))
    }
}
