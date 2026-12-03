package com.dominiczirbel.day2

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2aTest {
    @Test
    fun test() {
        assertEquals(16u, day2a(StringReader("obbvb")))
        assertEquals(11u, day2a(StringReader("roygbv")))
        assertEquals(30u, day2a(StringReader("vbgyor")))
        assertEquals(35u, day2a(StringReader("vvvvvv")))

        assertEquals(3384u, Path("inputs/day2.txt").bufferedReader().use { reader -> day2a(reader) })
    }
}
