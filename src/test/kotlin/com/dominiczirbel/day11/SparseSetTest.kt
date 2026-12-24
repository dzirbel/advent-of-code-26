package com.dominiczirbel.day11

import com.dominiczirbel.KnownIssue
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class SparseSetTest {
    @Category(KnownIssue::class)
    @Test
    fun bridgingAGapPreservesTheFarEndOfAnOverlappingRange() {
        // Adding 3..6 touches 1..2 and overlaps 5..8. The current merge drops 7 and 8.
        val set = SparseSet() + (1L..2L) + (5L..8L) + (3L..6L)
        assertEquals((1L..8L).toSet(), set.toSet())
    }

    @Test
    fun test() {
        var set = SparseSet()

        assertEquals(0, set.size)

        set += SparseSet(0)
        assertEquals(1, set.ranges.size)
        assertEquals(1, set.size)
        assertEquals(setOf(0L), set.toSet())

        set += 10L
        assertEquals(1, set.ranges.size)
        assertEquals(1, set.size)
        assertEquals(setOf(10L), set.toSet())

        set -= 5L
        assertEquals(1, set.ranges.size)
        assertEquals(1, set.size)
        assertEquals(setOf(5L), set.toSet())

        set += 12L..17L
        assertEquals(2, set.ranges.size)
        assertEquals(7, set.size)
        assertEquals(setOf(5L, 12L, 13L, 14L, 15L, 16L, 17L), set.toSet())

        set += 12L..17L
        assertEquals(2, set.ranges.size)
        assertEquals(7, set.size)
        assertEquals(setOf(5L, 12L, 13L, 14L, 15L, 16L, 17L), set.toSet())

        set += 13L..14L
        assertEquals(2, set.ranges.size)
        assertEquals(7, set.size)
        assertEquals(setOf(5L, 12L, 13L, 14L, 15L, 16L, 17L), set.toSet())

        set += 15L..20L
        assertEquals(2, set.ranges.size)
        assertEquals(10, set.size)
        assertEquals(setOf(5L, 12L, 13L, 14L, 15L, 16L, 17L, 18L, 19L, 20L), set.toSet())

        set = set.intersect(10L..15L)
        assertEquals(1, set.ranges.size)
        assertEquals(4, set.size)
        assertEquals(setOf(12L, 13L, 14L, 15L), set.toSet())

        set = set.intersect(10L..15L)
        assertEquals(1, set.ranges.size)
        assertEquals(4, set.size)
        assertEquals(setOf(12L, 13L, 14L, 15L), set.toSet())
    }

    @Test
    fun test2() {
        var set = SparseSet(1L) + SparseSet(2L) + SparseSet(3L)
        assertEquals(1, set.ranges.size)
        assertEquals(3, set.size)
        assertEquals(setOf(1L, 2L, 3L), set.toSet())

        set += (7L..9L)
        assertEquals(2, set.ranges.size)
        assertEquals(6, set.size)
        assertEquals(setOf(1L, 2L, 3L, 7L, 8L, 9L), set.toSet())

        set += (4L..6L)
        assertEquals(1, set.ranges.size)
        assertEquals(9, set.size)
        assertEquals(setOf(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L), set.toSet())

        set += (0L..0L)
        assertEquals(1, set.ranges.size)
        assertEquals(10, set.size)
        assertEquals(setOf(0L, 1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L), set.toSet())

        set += (10L..10L)
        assertEquals(1, set.ranges.size)
        assertEquals(11, set.size)
        assertEquals(setOf(0L, 1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L), set.toSet())
    }
}
