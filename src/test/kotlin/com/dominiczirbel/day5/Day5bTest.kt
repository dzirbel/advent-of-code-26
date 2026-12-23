package com.dominiczirbel.day5

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5bTest {
    @Test
    fun test() {
        assertEquals(35332647, day5b("[9] [*9] [/2] [1->9] [oct] [bksp]".asSource()))
        assertEquals(41068008, day5b(InputSource(day = 5)))
    }
}
