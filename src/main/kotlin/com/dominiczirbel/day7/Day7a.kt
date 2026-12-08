package com.dominiczirbel.day7

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day7.txt" }
    val result = Path(path).bufferedReader().use { reader -> day7a(reader) }
    println(result)
}

fun day7a(reader: Reader): Day7Location {
    val instructions = reader.readLines()
        .associate { line ->
            val instruction = Day7Instruction.from(line)
            instruction.id to instruction
        }

    val resolvedLocations = mutableMapOf<Day7Id, Day7Location>()

    fun resolve(id: Day7Id): Day7Location {
        resolvedLocations[id]?.let { return it }
        val instruction = instructions[id] ?: error("${id.value} not found")
        return when (instruction) {
            is Day7Instruction.Location -> instruction.location
            is Day7Instruction.Offset -> resolve(instruction.ref) + instruction.offset
            is Day7Instruction.Between -> resolve(instruction.ref1).between(resolve(instruction.ref2))
        }
            .also { resolvedLocations[id] = it }
    }

    return resolve(id = Day7Id("SHOVEL"))
}
