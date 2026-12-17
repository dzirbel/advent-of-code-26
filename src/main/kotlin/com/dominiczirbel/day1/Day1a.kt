package com.dominiczirbel.day1

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day1.txt" }
    val result = Path(path).bufferedReader().use { reader -> day1a(reader) }
    println(result)
}

fun day1a(reader: Reader): Int {
    return reader.useLines { lines ->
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
