package com.dominiczirbel.day1

import kotlin.io.path.Path
import kotlin.test.Test
import kotlin.test.assertEquals

class Day1aTest {
    @Test
    fun test() {
        assertEquals(186276, day1a(Path("inputs/day1-test1.txt")))

        assertEquals(369234600, day1a(Path("inputs/day1.txt")))
    }
}
