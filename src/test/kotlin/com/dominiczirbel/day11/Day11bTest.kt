package com.dominiczirbel.day11

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.SlowTest
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day11bTest {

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

        assertEquals(40, day11b(case.asSource()))
    }

    @Category(SlowTest::class)
    @Test
    fun solution() = assertEquals(225739115348332, day11b(InputSource(day = 11)))

    @Test
    fun skipAndExecuteBranchesCanHaveZeroOneOrTwoPreimages() {
        // 2026 is moved away and 2025 cannot move up.
        assertEquals(0L, day11b("acc = acc + 1 if acc > 2025".asSource()))
        // The reflection fixes 2026.
        assertEquals(1L, day11b("acc = 4052 - acc if acc > 2025".asSource()))
        // Both -2026 and 2026 give the target, including a negative location ID.
        assertEquals(2L, day11b("acc = 0 - acc if acc < 0".asSource()))
    }

    @Test
    fun shortProgramsMatchExhaustiveForwardExecution() {
        // Work in offsets from 2026. Each operation changes the absolute offset by at most two,
        // so no location outside [-6, 6] in these coordinates can reach zero in three steps.
        val operations = mapOf<String, (Int) -> Int>(
            "acc = acc + 2" to { it + 2 },
            "acc = 4051 - acc" to { -1 - it },
            "acc = acc + 1 if acc < 2026" to { if (it < 0) it + 1 else it },
            "acc = acc + -2 if acc > 2026" to { if (it > 0) it - 2 else it },
            "acc = 4052 - acc if acc < 2027" to { if (it < 1) -it else it },
            "acc = 4054 - acc if acc > 2025" to { if (it > -1) 2 - it else it },
        )
        for ((a, first) in operations) {
            for ((b, second) in operations) {
                for ((c, third) in operations) {
                    val program = "$a\n$b\n$c"
                    val count = (-6..6).count { third(second(first(it))) == 0 }
                    assertEquals(count.toLong(), day11b(program.asSource()), program)
                }
            }
        }
    }

    @Test
    fun fortyConditionalShiftsCollapseATrillionLocations() {
        // Clear each bit of the offset from 2026, high bit first. Exactly offsets 0 until 2^40
        // reach zero. Negative offsets never move, and larger ones cannot drop far enough.
        val program = (39 downTo 0).joinToString("\n") { bit ->
            val shift = 1L shl bit
            "acc = acc + -$shift if acc > ${2026 + shift - 1}"
        }
        assertEquals(1L shl 40, day11b(program.asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun strictThresholdAtLongMaximumDoesNotWrap() {
        // Only 2026 itself qualifies. The inverse currently wraps MAX_VALUE + 1 to MIN_VALUE.
        val program = "acc = acc + 1 if acc > ${Long.MAX_VALUE}"
        assertEquals(1L, day11b(program.asSource()))
    }
}
