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
}
