package com.dominiczirbel.day5

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day5aTest {

    @Test
    fun example() {
        assertEquals(4268, day5a("[9] [*9] [/2] [1->9] [oct] [bksp]".asSource()))
    }

    @Test
    fun solution() = assertEquals(18787, day5a(InputSource(day = 5)))

    @Test
    fun includesShorterSequencesAndStopsAfterThreePresses() {
        assertEquals(7 + 77 + 777, day5a("[7]".asSource()))
    }

    @Test
    fun differentSequencesCanReachTheSameDisplay() {
        // Appending 1 and multiplying by 11 both produce 11 from 1.
        assertEquals(1 + 11 + 111 + 121, day5a("[1] [*11]".asSource()))
    }

    @Test
    fun replacementCanStartAtZeroAndChangesEveryOccurrence() {
        // After 9 and 900, the third press can produce 999 or exceed four digits.
        assertEquals(9 + 900 + 999 + 90_000, day5a("[0->9] [*100]".asSource()))
    }

    @Test
    fun divisionRoundsDownBeforeTheNextPress() {
        // 7 / 2 gives 3, from which both 37 and 1 are reachable.
        assertEquals(7 + 77 + 3 + 777 + 38 + 37 + 1, day5a("[7] [/2]".asSource()))
    }

    @Test
    fun octalDigitsBecomeTheNextDecimalDisplay() {
        // 9 becomes 11, then either 13 via octal again or 1 via backspace.
        assertEquals(9 + 11 + 13 + 1, day5a("[0->9] [oct] [bksp]".asSource()))
    }

    @Test
    fun allDigitsReachEveryValueThrough999() {
        val digits = (0..9).joinToString(" ") { "[$it]" }
        assertEquals((0..999).sum(), day5a(digits.asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun appendCanAddMoreThanOneDigitPerPress() {
        // The prompt defines A in [A] as a number. The parser only accepts a single digit.
        assertEquals(12 + 1212 + 121212, day5a("[12]".asSource()))
    }
}
