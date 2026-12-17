package com.dominiczirbel.day9

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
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

        assertEquals(50104uL, day9a(sourceOfText(case1)))
        assertEquals(290521uL, day9a(sourceOfText(case2)))
        assertEquals(1853455uL, day9a(sourceOfText(case3)))
        assertEquals(7987654246uL, sourceOf("inputs/day9.txt").use { source -> day9a(source) })
    }
}
