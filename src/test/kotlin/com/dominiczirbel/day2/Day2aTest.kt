package com.dominiczirbel.day2

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2aTest {

    @Test
    fun example() {
        assertEquals(16u, day2a("obbvb".asSource()))
        assertEquals(11u, day2a("roygbv".asSource()))
        assertEquals(30u, day2a("vbgyor".asSource()))
        assertEquals(35u, day2a("vvvvvv".asSource()))
    }

    @Test
    fun solution() = assertEquals(3384u, day2a(InputSource(day = 2)))
}
