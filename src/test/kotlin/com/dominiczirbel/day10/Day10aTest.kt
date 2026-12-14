package com.dominiczirbel.day10

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10aTest {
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

        assertEquals(28uL, day10a(StringReader(region1)))
        assertEquals(36uL, day10a(StringReader(region2)))
        assertEquals(48uL, day10a(StringReader(region3)))
        assertEquals(48384uL, day10a(StringReader(allRegions)))
        assertEquals(37190016000uL, Path("inputs/day10.txt").bufferedReader().use { reader -> day10a(reader) })
    }
}
