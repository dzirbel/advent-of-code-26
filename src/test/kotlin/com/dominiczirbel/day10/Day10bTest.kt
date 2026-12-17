package com.dominiczirbel.day10

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(21uL, day10b(sourceOfText(region1)))
        assertEquals(16uL, day10b(sourceOfText(region2)))
        assertEquals(34uL, day10b(sourceOfText(region3)))
        assertEquals(11424uL, day10b(sourceOfText(allRegions)))
        assertEquals(695520000uL, sourceOf("inputs/day10.txt").use { source -> day10b(source) })
    }
}
