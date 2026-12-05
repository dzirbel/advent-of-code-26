package com.dominiczirbel.day3

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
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

        assertEquals(1u, day3b(StringReader(case1)))
        assertEquals(1u, day3b(StringReader(case2)))

        assertEquals(
            1u,
            day3b(
                StringReader(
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
                StringReader(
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
                StringReader(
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
                StringReader(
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
                StringReader(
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
                StringReader(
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

        assertEquals(1865u, Path("inputs/day3.txt").bufferedReader().use { reader -> day3b(reader) })
    }
}
