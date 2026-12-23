package com.dominiczirbel.day5

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5aTest {
    @Test
    fun test() {
        assertEquals(4268, day5a("[9] [*9] [/2] [1->9] [oct] [bksp]".asSource()))
        assertEquals(18787, day5a(InputSource(day = 5)))
    }
}
