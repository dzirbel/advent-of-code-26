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
}
