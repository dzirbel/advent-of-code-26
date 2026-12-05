package com.dominiczirbel.day4

import java.io.StringReader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader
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

        assertEquals(16, day4b(StringReader(test)))

        assertEquals(1965, Path("inputs/day4.txt").bufferedReader().use { reader -> day4b(reader) })
    }
}
