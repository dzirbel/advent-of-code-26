package com.dominiczirbel.day11

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day11.txt" }
    val result = Path(path).bufferedReader().use { reader -> day11a(reader) }
    println(result)
}

fun day11a(reader: Reader): Long {
    val instructions = reader.readLines().map { Instruction.parse(it) }
    return instructions.fold(2026L) { acc, instruction -> instruction.evaluate(acc) }
}
