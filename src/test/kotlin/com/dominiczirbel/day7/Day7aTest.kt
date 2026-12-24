package com.dominiczirbel.day7

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day7aTest {

    @Test
    fun example() {
        val case = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
        """.trimIndent()

        assertEquals(Day7Location(x = 10185, y = 13797), day7a(case.asSource()))
    }

    @Test
    fun solution() = assertEquals(Day7Location(x = 15286, y = 14726), day7a(InputSource(day = 7)))

    @Test
    fun onlyTheExactTargetAndItsDependenciesMatter() {
        val input = """
            SHOVELS is between MISSING and UNKNOWN
            SHOVEL is at 0,-12
            X is at 10,20
        """.trimIndent()
        assertEquals(Day7Location(0, -12), day7a(input.asSource()))
    }

    @Test
    fun signedOffsetsCanCrossBothAxes() {
        val input = """
            SHOVEL is -15,+20 from BASE
            BASE is at 8,-11
        """.trimIndent()
        assertEquals(Day7Location(-7, 9), day7a(input.asSource()))
    }

    @Test
    fun repeatedBranchesShareAPreviousMidpoint() {
        // Each pair of offsets averages to (+1, +2). Give all dependencies in reverse order.
        val lines = buildList {
            add("START is at 90,20")
            var previous = "START"
            for (id in 'A'..'L') {
                add("LEFT$id is -2,+5 from $previous")
                add("RIGHT$id is +4,-1 from $previous")
                add("MID$id is between LEFT$id and RIGHT$id")
                previous = "MID$id"
            }
            add("SHOVEL is +0,-0 from $previous")
        }
        assertEquals(Day7Location(102, 44), day7a(lines.reversed().joinToString("\n").asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun midpointFitsEvenWhenTheSumOfCoordinatesOverflows() {
        // The solver adds the endpoints as Ints before dividing by two.
        val input = """
            A is at 1500000000,0
            B is at 1500000002,8
            SHOVEL is between A and B
        """.trimIndent()
        assertEquals(Day7Location(1_500_000_001, 4), day7a(input.asSource()))
    }
}
