package com.dominiczirbel.day7

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day7.txt" }
    val result = Path(path).bufferedReader().use { reader -> day7b(reader) }
    println(result)
}

fun day7b(reader: Reader): Day7Location {
    val instructions = reader.readLines()
        .associate { line ->
            val instruction = Day7Instruction.from(line)
            instruction.id to instruction
        }

    val resolvedLocations = mutableMapOf<Day7Id, Day7Location>()

    fun resolve(id: Day7Id): Day7Location {
        println("resolving ${id.value}")
        resolvedLocations[id]?.let { return it }
        val instruction = instructions[id]
        return when (instruction) {
            is Day7Instruction.Location -> instruction.location
            is Day7Instruction.Offset -> resolve(instruction.ref) + instruction.offset
            is Day7Instruction.Between -> resolve(instruction.ref1).between(resolve(instruction.ref2))
            null -> {
                for (i in instructions.values) {
                    when (i) {
                        // i.id = id + offset -> id = i.id - offset
                        is Day7Instruction.Offset if i.ref == id -> return resolve(i.id) - i.offset

                        // i.id = (id + id.ref2) / 2 -> id = (2 * i.id) - id.ref2
                        is Day7Instruction.Between if i.ref1 == id -> return (resolve(i.id) * 2) - resolve(i.ref2)

                        // i.id = (id.ref1 + id) / 2 -> id = (2 * i.id) - id.ref1
                        is Day7Instruction.Between if i.ref2 == id -> return (resolve(i.id) * 2) - resolve(i.ref1)

                        else -> Unit
                    }
                }

                error("TODO")
            }
        }
            .also { resolvedLocations[id] = it }
    }

    return resolve(id = Day7Id("X"))
}
