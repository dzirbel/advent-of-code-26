package com.dominiczirbel.day5

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5bTest {

    @Test
    fun example() {
        assertEquals(35332647, day5b("[9] [*9] [/2] [1->9] [oct] [bksp]".asSource()))
    }

    @Test
    fun solution() = assertEquals(41068008, day5b(InputSource(day = 5)))
}
