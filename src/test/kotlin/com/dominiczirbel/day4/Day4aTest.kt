package com.dominiczirbel.day4

import com.dominiczirbel.sourceOf
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4aTest {
    @Test
    fun test() {
        assertEquals(3, day4("rgbrgbrgbr"))
        assertEquals(2, day4("?rv"))
        assertEquals(5, day4("o??v???y"))
        assertEquals(4, day4("??bg?v??"))
        assertEquals(1, day4("??b?????"))
        assertEquals(1, day4("???"))

        assertEquals(8005, sourceOf("inputs/day4.txt").use { source -> day4a(source) })
    }
}
