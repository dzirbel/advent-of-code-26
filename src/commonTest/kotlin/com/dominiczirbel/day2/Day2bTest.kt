package com.dominiczirbel.day2

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2bTest {
    @Test
    fun test() {
        assertEquals(32u, day2b(StringReader("rybryb")))
        assertEquals(33u, day2b(StringReader("vrvbvg")))
        assertEquals(55u, day2b(StringReader("groovyyoyo")))
        assertEquals(103u, day2b(StringReader("roygbvroygbvroygbv")))

        assertEquals(5587u, Path("inputs/day2.txt").bufferedReader().use { reader -> day2b(reader) })
    }
}
