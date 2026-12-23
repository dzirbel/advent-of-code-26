package com.dominiczirbel.day12

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12aTest {
    @Test
    fun test() {
        val case1 = """
            Room "T":

            TTT
            TTT
            TTT

            #.#
            ...
            #.#
        """.trimIndent()

        val case2 = """
            Room "T":

            92tt9
            2929t
            TTt2T
            ttt29
            99t9t

            ##.##
            ##..#
            ..#..
            #...#
            ##.##


            Room "t":

            t9tt9
            9t2tt
            t9t9t
            tt22t
            9tt29

            ##.##
            ##..#
            ..#..
            #..##
            ##.##


            Room "9":

            92229
            ttt9t
            t2ttt
            t9t29
            9tt9t

            ##.##
            ###.#
            ..#..
            #.###
            ##.##


            Room "2":

            92299
            222t2
            222t2
            9t222
            29229

            ##.##
            #..##
            ..#..
            ##..#
            ##.##
        """.trimIndent()

        assertEquals(2, day12a(case1.asSource(), expansions = -1))
        assertEquals(8, day12a(case1.asSource(), expansions = 0))
        assertEquals(26, day12a(case1.asSource(), expansions = 1))

        assertEquals(6, day12a(case2.asSource(), expansions = -1))
        assertEquals(40, day12a(case2.asSource(), expansions = 0))
        assertEquals(222, day12a(case2.asSource(), expansions = 1))
        assertEquals(19472200, day12a(case2.asSource()))

        assertEquals(941195205437408L, day12a(InputSource(day = 12)))
    }
}
