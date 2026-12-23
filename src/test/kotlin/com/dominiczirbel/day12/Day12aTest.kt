package com.dominiczirbel.day12

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12aTest {

    private val exampleInput = """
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

    @Test
    fun example() {
        assertEquals(19472200, day12a(exampleInput.asSource()))
    }

    @Test
    fun solution() = assertEquals(941195205437408L, day12a(InputSource(day = 12)))

    @Test
    fun singleRoom() {
        val case = """
            Room "T":

            TTT
            TTT
            TTT

            #.#
            ...
            #.#
        """.trimIndent()

        assertEquals(2, day12a(case.asSource(), expansions = -1))
        assertEquals(8, day12a(case.asSource(), expansions = 0))
        assertEquals(26, day12a(case.asSource(), expansions = 1))
    }

    @Test
    fun partialExpansions() {
        assertEquals(6, day12a(exampleInput.asSource(), expansions = -1))
        assertEquals(40, day12a(exampleInput.asSource(), expansions = 0))
        assertEquals(222, day12a(exampleInput.asSource(), expansions = 1))
    }
}
