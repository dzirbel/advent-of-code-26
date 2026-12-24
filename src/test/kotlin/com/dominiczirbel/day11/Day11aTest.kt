package com.dominiczirbel.day11

import com.dominiczirbel.InputSource
import com.dominiczirbel.asSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day11aTest {

    @Test
    fun example() {
        val case = """
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
        """.trimIndent()

        assertEquals(3545L, day11a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(70726476L, day11a(InputSource(day = 11)))

    @Test
    fun neitherStrictComparisonIncludesEquality() {
        val program = """
            acc = acc + 1 if acc < 2026
            acc = acc + -10 if acc > 2026
        """.trimIndent()
        assertEquals(2026L, day11a(program.asSource()))
    }

    @Test
    fun eachConditionReadsTheUpdatedAccumulator() {
        val program = """
            acc = acc + -2029 if acc > 2025
            acc = -10 - acc if acc < -2
            acc = acc + 8 if acc < -6
            acc = acc + 8 if acc < -6
        """.trimIndent()
        // 2026 -> -3 -> -7 -> 1. The repeated instruction is skipped.
        assertEquals(1L, day11a(program.asSource()))
    }

    @Test
    fun subtractionCanProduceALargeNegativeLocation() {
        val program = """
            acc = acc + 4000000000
            acc = 20 - acc if acc > 4000000000
        """.trimIndent()
        assertEquals(-4_000_002_006L, day11a(program.asSource()))
    }

    @Test
    fun repeatedInstructionsStopChangingTheAccumulatorAtTheThreshold() {
        val program = "acc = acc + -1 if acc > 0\n".repeat(10_000)
        assertEquals(0L, day11a(program.asSource()))
    }
}
