package com.dominiczirbel.day1

import kotlin.io.path.Path
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1bTest {
    @Test
    fun test() {
        assertEquals(193050, day1b(Path("inputs/day1-test1.txt")))

        assertEquals(449414595, day1b(Path("inputs/day1.txt")))
    }
}
