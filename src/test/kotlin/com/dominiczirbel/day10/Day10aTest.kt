package com.dominiczirbel.day10

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(28uL, day10a(sourceOfText(region1)))
        assertEquals(36uL, day10a(sourceOfText(region2)))
        assertEquals(48uL, day10a(sourceOfText(region3)))
        assertEquals(48384uL, day10a(sourceOfText(allRegions)))
        assertEquals(37190016000uL, sourceOf("inputs/day10.txt").use { source -> day10a(source) })
    }
}
