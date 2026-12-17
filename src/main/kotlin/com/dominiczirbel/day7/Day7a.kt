package com.dominiczirbel.day7

import com.dominiczirbel.readLines
import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day7.txt" }
    val result = sourceOf(path).use { source -> day7a(source) }
    println(result)
}

fun day7a(source: Source): Day7Location {
    val instructions = source.readLines()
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
