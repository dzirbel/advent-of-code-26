package com.dominiczirbel.day2

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2bTest {

    @Test
    fun example() {
        assertEquals(32u, day2b("rybryb".asSource()))
        assertEquals(33u, day2b("vrvbvg".asSource()))
        assertEquals(55u, day2b("groovyyoyo".asSource()))
        assertEquals(103u, day2b("roygbvroygbvroygbv".asSource()))
    }

    @Test
    fun solution() = assertEquals(5587u, day2b(InputSource(day = 2)))
}
