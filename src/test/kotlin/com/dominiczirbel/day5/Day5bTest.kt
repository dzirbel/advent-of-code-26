package com.dominiczirbel.day5

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5bTest {
    @Test
    fun test() {
        assertEquals(35332647, day5b(StringReader("[9] [*9] [/2] [1->9] [oct] [bksp]")))
        assertEquals(41068008, Path("inputs/day5.txt").bufferedReader().use { reader -> day5b(reader) })
    }
}
