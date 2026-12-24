package com.dominiczirbel.day5

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5bTest {

    @Test
    fun example() {
        assertEquals(35332647, day5b("[9] [*9] [/2] [1->9] [oct] [bksp]".asSource()))
    }

    @Test
    fun solution() = assertEquals(41068008, day5b(InputSource(day = 5)))

    @Test
    fun everyButtonLeavesZeroUnchanged() {
        assertEquals(0, day5b("[0] [*11] [/7] [oct] [bksp] [9->1]".asSource()))
    }

    @Test
    fun fourDigitsAreAllowedButFiveAreRejected() {
        assertEquals(1 + 9999, day5b("[0->1] [*9999]".asSource()))
        assertEquals(1, day5b("[0->1] [*10000]".asSource()))
    }

    @Test
    fun aReplacementCanFillTheDisplayButCannotExtendItPastTheLimit() {
        // 12 -> 1212 would make 12121212 on the next press.
        assertEquals(12 + 1212, day5b("[0->12] [12->1212]".asSource()))
    }

    @Test
    fun continuesUntilNoNewValuesAreReachable() {
        // No power of three in this range contains a zero, so replacement only starts the chain.
        assertEquals(1 + 3 + 9 + 27 + 81 + 243 + 729 + 2187 + 6561, day5b("[0->1] [*3]".asSource()))
    }

    @Test
    fun allDigitsReachEveryDisplayDespiteCyclesAndRepeatedPaths() {
        val digits = (0..9).joinToString(" ") { "[$it]" }
        assertEquals((0..9999).sum(), day5b("$digits [bksp] [oct]".asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun anOversizedProductCannotWrapIntoAnAllowedDisplay() {
        // 7 * 613566757 = 2^32 + 3, which wraps to 3 before the solver checks the limit.
        assertEquals(7, day5b("[0->7] [*613566757]".asSource()))
    }
}
