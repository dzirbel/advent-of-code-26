package com.dominiczirbel.day3

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3bTest {

    @Test
    fun example() {
        val case1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        assertEquals(1u, day3b(case1.asSource()))

        val case2 = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()
        assertEquals(1u, day3b(case2.asSource()))

        val case3 = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent()
        assertEquals(1u, day3b(case3.asSource()))

        val case4 = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent()
        assertEquals(1u, day3b(case4.asSource()))

        val case5 = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent()
        assertEquals(6u, day3b(case5.asSource()))

        val case6 = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
        assertEquals(6u, day3b(case6.asSource()))

        val case7 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
        assertEquals(5u, day3b(case7.asSource()))

        val case8 = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent()
        assertEquals(196u, day3b(case8.asSource()))
    }

    @Test
    fun solution() = assertEquals(1865u, day3b(InputSource(day = 3)))
}
