package com.dominiczirbel.day5

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5aTest {
    @Test
    fun test() {
        assertEquals(4268, day5a(sourceOfText("[9] [*9] [/2] [1->9] [oct] [bksp]")))
        assertEquals(18787, sourceOf("inputs/day5.txt").use { source -> day5a(source) })
    }
}
