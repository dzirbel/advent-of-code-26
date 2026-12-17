package com.dominiczirbel.day5

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5bTest {
    @Test
    fun test() {
        assertEquals(35332647, day5b(sourceOfText("[9] [*9] [/2] [1->9] [oct] [bksp]")))
        assertEquals(41068008, sourceOf("inputs/day5.txt").use { source -> day5b(source) })
    }
}
