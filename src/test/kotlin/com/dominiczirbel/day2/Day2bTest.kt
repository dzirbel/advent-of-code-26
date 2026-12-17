package com.dominiczirbel.day2

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2bTest {
    @Test
    fun test() {
        assertEquals(32u, day2b(sourceOfText("rybryb")))
        assertEquals(33u, day2b(sourceOfText("vrvbvg")))
        assertEquals(55u, day2b(sourceOfText("groovyyoyo")))
        assertEquals(103u, day2b(sourceOfText("roygbvroygbvroygbv")))

        assertEquals(5587u, sourceOf("inputs/day2.txt").use { source -> day2b(source) })
    }
}
