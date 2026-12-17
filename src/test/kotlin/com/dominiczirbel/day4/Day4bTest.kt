package com.dominiczirbel.day4

import com.dominiczirbel.sourceOf
import com.dominiczirbel.sourceOfText
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4bTest {
    @Test
    fun test() {
        val test = """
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

        assertEquals(16, day4b(sourceOfText(test)))

        assertEquals(1965, sourceOf("inputs/day4.txt").use { source -> day4b(source) })
    }
}
