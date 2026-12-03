package com.dominiczirbel.day1

import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.useLines

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day1.txt" }
    println(day1a(path = Path(path)))
}

fun day1a(path: Path): Int {
    return path.useLines { lines ->
        val frequencies = mutableMapOf<Int, Int>()
        for (line in lines) {
            val id = line.toInt()
            frequencies.compute(id) { _, count -> (count ?: 0) + 1 }
        }

        frequencies.asSequence()
            .sortedByDescending { (_, count) -> count }
            .take(3)
            .map { (id, _) -> id }
            .reduce { acc, id -> acc * id }
    }
}
