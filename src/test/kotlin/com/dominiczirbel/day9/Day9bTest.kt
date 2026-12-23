package com.dominiczirbel.day9

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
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
}
