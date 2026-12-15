package com.dominiczirbel.day11

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day11.txt" }
    val result = Path(path).bufferedReader().use { reader -> day11b(reader) }
    println(result)
}

fun day11b(reader: Reader): Long {
    val instructions = reader.readLines().map { Instruction.parse(it) }

    return instructions
        .reversed()
        .fold(SparseSet(2026)) { outputs, instruction -> instruction.possibleInputs(outputs) }
        .size
}

private fun Instruction.possibleInputs(outputs: SparseSet): SparseSet {
    val inverse = if (add) outputs - amount else -outputs + amount

    if (condition == null) return inverse

    // condition not satisfied; skip the computation
    // retain the outputs which are less-or-equal to the amount
    val x = outputs.intersect(condition.unsatisfyingRange)

    // retain the inverse set which satisfies the condition
    val y = inverse.intersect(condition.satisfyingRange)

    return x + y
}

class SparseSet(val ranges: List<LongRange>) {
    constructor() : this(ranges = mutableListOf())
    constructor(item: Long) : this(ranges = mutableListOf(item..item))

    val size: Long
        get() = ranges.sumOf { it.last - it.first + 1 }

    fun toSet(): Set<Long> = ranges.flatMapTo(mutableSetOf()) { it.toSet() }

    operator fun plus(shift: Long): SparseSet {
        return SparseSet(ranges = ranges.map { range -> (range.first + shift)..(range.last + shift) })
    }

    operator fun minus(shift: Long): SparseSet {
        return SparseSet(ranges = ranges.map { range -> (range.first - shift)..(range.last - shift) })
    }

    operator fun unaryMinus(): SparseSet {
        return SparseSet(ranges = ranges.map { range -> (-range.last)..(-range.first) }.reversed())
    }

    operator fun plus(set: SparseSet): SparseSet = ranges.fold(set) { acc, range -> acc.plus(range) }

    operator fun plus(range: LongRange): SparseSet {
        val keep: Int // number ranges at the start to keep
        val keepLast: Int
        val rangeFirst: Long
        val rangeLast: Long

        val belowIndex = searchFor(range.first)
        if (belowIndex < 0) {
            // start of new range not included in the set yet
            val insertionPoint = -belowIndex - 1
            keep = insertionPoint
            rangeFirst = range.first
        } else {
            // start of new range intersects with an existing range
            keep = belowIndex
            rangeFirst = ranges[belowIndex].first
        }

        val aboveIndex = searchFor(range.last)
        if (aboveIndex < 0) {
            // end of new range not included in the set yet
            val insertionPoint = -aboveIndex - 1
            keepLast = ranges.size - insertionPoint
            rangeLast = range.last
        } else {
            // start of new range intersects with an existing range
            keepLast = ranges.size - aboveIndex - 1
            rangeLast = ranges[aboveIndex].last
        }

        // println("$this + $range : keep $keep | $rangeFirst..$rangeLast | keep $keepLast")

        val newRanges = buildList {
            val before = ranges.getOrNull(keep - 1)
            val after = ranges.getOrNull(ranges.size - keepLast)

            when {
                before?.after == rangeFirst && after?.before == rangeLast -> {
                    addAll(ranges.take(keep - 1))
                    add(before.first..after.last)
                    addAll(ranges.takeLast(keepLast - 1))
                }

                before?.after == rangeFirst -> {
                    addAll(ranges.take(keep - 1))
                    add(before.first..range.last)
                    addAll(ranges.takeLast(keepLast))
                }

                after?.before == rangeLast -> {
                    addAll(ranges.take(keep))
                    add(range.first..after.last)
                    addAll(ranges.takeLast(keepLast - 1))
                }

                else -> {
                    addAll(ranges.take(keep))
                    add(rangeFirst..rangeLast)
                    addAll(ranges.takeLast(keepLast))
                }
            }
        }

        return SparseSet(newRanges)
    }

    // return the intersection up to OR EQUAL TO the given max
    fun intersectBelow(max: Long): SparseSet {
        if (max == Long.MAX_VALUE) return this

        val index = searchFor(max)
        return if (index < 0) {
            val insertionPoint = -index - 1
            SparseSet(ranges = ranges.take(insertionPoint))
        } else {
            SparseSet(ranges = ranges.take(index).plusElement(ranges[index].first..max))
        }
    }

    // return the intersection up to OR EQUAL TO the given max
    fun intersectAbove(min: Long): SparseSet {
        if (min == Long.MIN_VALUE) return this

        val index = searchFor(min)
        return if (index < 0) {
            val insertionPoint = -index - 1
            SparseSet(ranges = ranges.drop(insertionPoint))
        } else {
            val hit = ranges[index]
            check(min in hit)
            val newHit = min..hit.last

            val others = ranges.drop(index).toMutableList()
            if (newHit.any()) {
                others.removeAt(0)
                others.add(0, newHit)
            }

            SparseSet(others)
        }
    }

    fun intersect(range: LongRange) = intersectBelow(max = range.last).intersectAbove(min = range.first)

    private fun searchFor(item: Long) = ranges.binarySearch { range ->
        when {
            item < range.first -> 1
            item > range.last -> -1
            else -> 0
        }
    }

    private val LongRange.before: Long get() = first - 1
    private val LongRange.after: Long get() = last + 1
}
