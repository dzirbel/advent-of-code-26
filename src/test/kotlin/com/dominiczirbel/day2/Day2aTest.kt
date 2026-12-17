package com.dominiczirbel.day2

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day2aTest {
    @Test
    fun test() {
        assertEquals(16u, day2a(sourceOfText("obbvb")))
        assertEquals(11u, day2a(sourceOfText("roygbv")))
        assertEquals(30u, day2a(sourceOfText("vbgyor")))
        assertEquals(35u, day2a(sourceOfText("vvvvvv")))

        assertEquals(3384u, sourceOf("inputs/day2.txt").use { source -> day2a(source) })
    }
}
