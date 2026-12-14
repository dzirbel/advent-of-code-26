package com.dominiczirbel.day10

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10bTest {
    @Test
    fun test() {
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

        assertEquals(21uL, day10b(StringReader(region1)))
        assertEquals(16uL, day10b(StringReader(region2)))
        assertEquals(34uL, day10b(StringReader(region3)))
        assertEquals(11424uL, day10b(StringReader(allRegions)))
        assertEquals(695520000uL, Path("inputs/day10.txt").bufferedReader().use { reader -> day10b(reader) })
    }
}
