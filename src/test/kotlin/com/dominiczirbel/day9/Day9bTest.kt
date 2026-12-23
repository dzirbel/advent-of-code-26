package com.dominiczirbel.day9

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day9bTest {
    @Test
    fun test() {
        val case1 = """
            F-7
            |#|
            L-J
        """.trimIndent()

        val case1b = """
            ..
            ..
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

        assertEquals(50104uL, day9b(case1.asSource()))
        assertEquals(20060uL, day9b(case1b.asSource()))
        assertEquals(662985uL, day9b(case2.asSource()))
        assertEquals(2663193uL, day9b(case3.asSource()))
        assertEquals(8697144750uL, day9b(InputSource(day = 9)))
    }
}
