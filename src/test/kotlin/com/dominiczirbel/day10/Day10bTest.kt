package com.dominiczirbel.day10

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.SlowTest
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10bTest {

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

        assertEquals(21uL, day10b(region1.asSource()))
        assertEquals(16uL, day10b(region2.asSource()))
        assertEquals(34uL, day10b(region3.asSource()))
        assertEquals(11424uL, day10b(allRegions.asSource()))
    }

    @Category(SlowTest::class)
    @Test
    fun solution() = assertEquals(695520000uL, day10b(InputSource(day = 10)))

    @Test
    fun adjacentShelterTakesOneBroadcast() {
        assertEquals(1uL, day10b("####\n#S@#\n####".asSource()))
    }

    @Test
    fun aRobotMustLeaveItsShelterWhenTheLaneContinues() {
        // To gain the full difference between lane lengths, both robots must reach their
        // right walls together. Then they retrace the extra distance in sync.
        for (near in 1..4) for (far in near + 1..7) for (extra in 0..3) {
            val region = parallelLanes(near, far, extra)
            assertEquals((far + 2 * extra).toULong(), day10b(region.asSource()), "\n$region")
        }
    }

    @Test
    fun repeatedRegionsMultiplyPastTheSignedLongRange() {
        assertEquals(10_000_000_000_000_000_000uL, day10b(repeatedDetours.asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun aBlockedRobotCannotShareItsShelter() {
        // DD would stack both robots on the bottom shelter. LDR reaches distinct shelters.
        val region = """
            #####
            ##@.#
            #.@S#
            #.S.#
            #####
        """.trimIndent()
        assertEquals(3uL, day10b(region.asSource()))
    }
}
