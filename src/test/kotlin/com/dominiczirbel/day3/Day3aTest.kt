package com.dominiczirbel.day3

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3aTest {

    @Test
    fun example() {
        val case1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        assertEquals(1u, day3a(case1.asSource()))

        val case2 = """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent()
        assertEquals(1u, day3a(case2.asSource()))

        val case3 = """
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent()
        assertEquals(1u, day3a(case3.asSource()))

        val case4 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
        assertEquals(1u, day3a(case4.asSource()))

        val case5 = """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent()
        assertEquals(2u, day3a(case5.asSource()))

        val case6 = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent()
        assertEquals(2u, day3a(case6.asSource()))

        val case7 = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent()
        assertEquals(2u, day3a(case7.asSource()))

        val case8 = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent()
        assertEquals(2u, day3a(case8.asSource()))

        val case9 = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent()
        assertEquals(5u, day3a(case9.asSource()))

        val case10 = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()
        assertEquals(30u, day3a(case10.asSource()))
    }

    @Test
    fun solution() = assertEquals(382u, day3a(InputSource(day = 3)))
}
