package com.dominiczirbel.day9

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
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

        assertEquals(50104uL, day9b(StringReader(case1)))
        assertEquals(20060uL, day9b(StringReader(case1b)))
        assertEquals(662985uL, day9b(StringReader(case2)))
        assertEquals(2663193uL, day9b(StringReader(case3)))
        assertEquals(8697144750uL, Path("inputs/day9.txt").bufferedReader().use { reader -> day9b(reader) })
    }
}
