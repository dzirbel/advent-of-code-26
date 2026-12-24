package com.dominiczirbel.day4

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4bTest {

    @Test
    fun example() {
        val case = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent()

        assertEquals(16, day4b(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(1965, day4b(InputSource(day = 4)))

    @Test
    fun oneInstructionCanCoverAllLines() {
        assertEquals(1, day4b("r\nr\n?\n?\n".asSource()))
        assertEquals(1, day4b("?\n???\n?".asSource()))
    }

    @Test
    fun lineBreaksCanSplitARepeatAtAnyPosition() {
        val barcode = "roygbv".repeat(1_500) + "ro"
        for (width in listOf(1, 5, 6, 7, 257)) {
            val input = barcode.chunked(width).joinToString("\n")
            assertEquals(6, day4b(input.asSource()), "line width $width")
        }
    }

    @Test
    fun lastColorCanRuleOutEveryShorterPeriod() {
        val input = "r".repeat(2_048) + "\nb"
        assertEquals(2_049, day4b(input.asSource()))
    }
}
