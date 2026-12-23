package com.dominiczirbel.day11

import com.dominiczirbel.readLines
import com.dominiczirbel.runDay
import kotlinx.io.Source

fun main(args: Array<String>) = runDay("11a", args)

fun day11a(source: Source): Long {
    val instructions = source.readLines().map { Instruction.parse(it) }
    return instructions.fold(2026L) { acc, instruction -> instruction.evaluate(acc) }
}
