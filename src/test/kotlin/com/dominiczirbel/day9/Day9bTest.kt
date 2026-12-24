package com.dominiczirbel.day9

import com.dominiczirbel.InputSource
import com.dominiczirbel.SlowTest
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day9bTest {

    @Test
    fun example() {
        val case1 = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
        """.trimIndent()

        val case2 = """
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

        assertEquals(662985uL, day9b(case1.asSource()))
        assertEquals(2663193uL, day9b(case2.asSource()))
    }

    @Category(SlowTest::class)
    @Test
    fun solution() = assertEquals(8697144750uL, day9b(InputSource(day = 9)))

    @Test
    fun alreadyCompleteLoop() {
        val case = """
            F-7
            |#|
            L-J
        """.trimIndent()

        assertEquals(50104uL, day9b(case.asSource()))
    }

    @Test
    fun emptyTwoByTwoBoard() {
        val case = """
            ..
            ..
        """.trimIndent()

        assertEquals(20060uL, day9b(case.asSource()))
    }

    @Test
    fun circuitLengthExcludesObstructions() {
        assertEquals(50_104uL + 46uL * 2_001uL, day9b(shiftedRing.asSource()))
    }

    @Test
    fun rejectsTwoSmallLoopsEvenWhenAllMiddleTilesAreDamaged() {
        // Only F--7 / L--J forms a single circuit.
        for (board in damagedPerimeters) {
            assertEquals(78_078uL, day9b(board.asSource()), "\n$board")
        }
    }

    @Test
    fun aSingleInteriorClueSelectsTheCircuit() {
        // Among the six possible circuits on a 4x4 board, only one matches each of these clues.
        val cases = mapOf(
            '7' to 180_320uL, // F7F7 / |LJ| / |F7| / LJLJ
            '|' to 141_266uL, // F--7 / |F7| / |||| / LJLJ
            '-' to 166_253uL, // F--7 / |F-J / |L-7 / L--J
            'L' to 190_318uL, // F--7 / L7FJ / FJL7 / L--J
        )
        for ((clue, expected) in cases) {
            val board = "....\n....\n..$clue.\n...."
            assertEquals(expected, day9b(board.asSource()), "\n$board")
        }
    }
}
