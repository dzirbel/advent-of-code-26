package com.dominiczirbel.day9

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day9aTest {

    @Test
    fun example() {
        val case1 = """
            F-7
            |#|
            L-J
        """.trimIndent()

        val case2 = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent()

        val case3 = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
        """.trimIndent()

        assertEquals(50104uL, day9a(case1.asSource()))
        assertEquals(290521uL, day9a(case2.asSource()))
        assertEquals(1853455uL, day9a(case3.asSource()))
    }

    @Test
    fun solution() = assertEquals(7987654246uL, day9a(InputSource(day = 9)))

    @Test
    fun obstructionsGiveNoPrintTimeButStillShiftPositionFactors() {
        // The eight traces in intactBoard cost 46 before weighting. Move them right two and down one.
        assertEquals(50_104uL + 46uL * 2_001uL, day9a(shiftedRing.asSource()))
    }

    @Test
    fun leavesOnlyGenuinelyAmbiguousTilesUnprintedOnTwoByFourBoards() {
        // The two possibilities are F--7 / L--J and F7F7 / LJLJ. Any surviving straight
        // disambiguates all four middle tiles. Otherwise only the four corners are known.
        for (board in damagedPerimeters) {
            val expected = if ('-' in board) 78_078uL else 60_060uL
            assertEquals(expected, day9a(board.asSource()), "\n$board")
        }
    }

    @Test
    fun aSingleCluePropagatesBackToEarlierRows() {
        // The completed rows are F7F7, |LJ|, |F7| and LJLJ.
        val board = "....\n....\n..7.\n...."
        assertEquals(180_320uL, day9a(board.asSource()))
    }

    @Test
    fun stopsBeforeUsingTheSingleCircuitConstraint() {
        // Only F..7 / ...J / ..-7 / L--J can be deduced here.
        val board = "....\n....\n..-.\n...."
        assertEquals(135_188uL, day9a(board.asSource()))
    }
}
