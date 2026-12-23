package com.dominiczirbel.day4

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4aTest {
    @Test
    fun test() {
        assertEquals(3, day4a("rgbrgbrgbr".asSource()))
        assertEquals(2, day4a("?rv".asSource()))
        assertEquals(5, day4a("o??v???y".asSource()))
        assertEquals(4, day4a("??bg?v??".asSource()))
        assertEquals(1, day4a("??b?????".asSource()))
        assertEquals(1, day4a("???".asSource()))

        assertEquals(8005, day4a(InputSource(day = 4)))
    }
}
