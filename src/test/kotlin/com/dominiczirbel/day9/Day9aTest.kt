package com.dominiczirbel.day9

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day9aTest {
    @Test
    fun test() {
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

        assertEquals(50104uL, day9a(StringReader(case1)))
        assertEquals(290521uL, day9a(StringReader(case2)))
        assertEquals(1853455uL, day9a(StringReader(case3)))
        assertEquals(7987654246uL, Path("inputs/day9.txt").bufferedReader().use { reader -> day9a(reader) })
    }
}
