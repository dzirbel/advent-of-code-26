package com.dominiczirbel.day3

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(1u, day3b(sourceOfText(case1)))
        assertEquals(1u, day3b(sourceOfText(case2)))

        assertEquals(
            1u,
            day3b(
                sourceOfText(
                    """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                    """.trimIndent()
                )
            )
        )

        assertEquals(
            1u,
            day3b(
                sourceOfText(
                    """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                    """.trimIndent()
                )
            )
        )

        assertEquals(
            6u,
            day3b(
                sourceOfText(
                    """
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#
                    """.trimIndent()
                )
            )
        )

        assertEquals(
            6u,
            day3b(
                sourceOfText(
                    """
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..
                    """.trimIndent()
                )
            )
        )

        assertEquals(
            5u,
            day3b(
                sourceOfText(
                    """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                    """.trimIndent()
                )
            )
        )

        assertEquals(
            196u,
            day3b(
                sourceOfText(
                    """
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                    """.trimIndent()
                )
            )
        )

        assertEquals(1865u, sourceOf("inputs/day3.txt").use { source -> day3b(source) })
    }
}
