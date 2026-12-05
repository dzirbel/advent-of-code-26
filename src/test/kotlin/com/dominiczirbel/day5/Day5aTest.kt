package com.dominiczirbel.day5

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5aTest {
    @Test
    fun test() {
        assertEquals(4268, day5a(StringReader("[9] [*9] [/2] [1->9] [oct] [bksp]")))
        assertEquals(18787, Path("inputs/day5.txt").bufferedReader().use { reader -> day5a(reader) })
    }
}
