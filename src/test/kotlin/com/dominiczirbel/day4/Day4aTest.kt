package com.dominiczirbel.day4

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4aTest {

    @Test
    fun example() {
        val case = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent()

        assertEquals(16, day4a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(8005, day4a(InputSource(day = 4)))

    @Test
    fun individualBarcodes() {
        assertEquals(3, day4a("rgbrgbrgbr".asSource()))
        assertEquals(2, day4a("?rv".asSource()))
        assertEquals(5, day4a("o??v???y".asSource()))
        assertEquals(4, day4a("??bg?v??".asSource()))
        assertEquals(1, day4a("??b?????".asSource()))
        assertEquals(1, day4a("???".asSource()))
    }

    @Test
    fun eachLineRequiresItsOwnInstructionsEvenWhenRepeated() {
        assertEquals(4, day4a("r\nr\n?\n?\n".asSource()))
    }

    @Test
    fun wildcardsCannotBridgeConflictingKnownColors() {
        // Positions 2 and 6 conflict for periods one and two. A three-color program works.
        assertEquals(3, day4a("?r???b".asSource()))
    }
}
