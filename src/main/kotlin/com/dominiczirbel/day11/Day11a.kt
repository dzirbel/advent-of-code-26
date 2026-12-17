package com.dominiczirbel.day11

import com.dominiczirbel.lineSequence
import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day11.txt" }
    val result = sourceOf(path).use { source -> day11a(source) }
    println(result)
}

fun day11a(source: Source): Long {
    val instructions = source.lineSequence().map { Instruction.parse(it) }
    return instructions.fold(2026L) { acc, instruction -> instruction.evaluate(acc) }
}
