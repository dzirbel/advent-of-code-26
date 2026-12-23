package com.dominiczirbel.day3

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day3bTest {
    @Test
    fun test() {
        val case1 = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()

        val case2 = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()

        assertEquals(1u, day3b(case1.asSource()))
        assertEquals(1u, day3b(case2.asSource()))

        assertEquals(
            1u,
            day3b(
                """
                    ..#..
                    .....
                    #...#
                    .....
                    ..#..
                """.trimIndent().asSource()
            )
        )

        assertEquals(
            1u,
            day3b(
                """
                    ....#..
                    .......
                    #......
                    .......
                    ......#
                    .......
                    ..#....
                """.trimIndent().asSource()
            )
        )

        assertEquals(
            6u,
            day3b(
                """
                    #..#..#
                    .......
                    .......
                    #..#..#
                    .......
                    .......
                    #..#..#
                """.trimIndent().asSource()
            )
        )

        assertEquals(
            6u,
            day3b(
                """
                    ..#....
                    ....#..
                    .#....#
                    ...#...
                    #....#.
                    ..#....
                    ....#..
                """.trimIndent().asSource()
            )
        )

        assertEquals(
            5u,
            day3b(
                """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                """.trimIndent().asSource()
            )
        )

        assertEquals(
            196u,
            day3b(
                """
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                    #######
                """.trimIndent().asSource()
            )
        )

        assertEquals(1865u, day3b(InputSource(day = 3)))
    }
}
