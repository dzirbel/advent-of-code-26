package com.dominiczirbel

import com.dominiczirbel.day1.day1a
import com.dominiczirbel.day1.day1b
import com.dominiczirbel.day10.day10a
import com.dominiczirbel.day10.day10b
import com.dominiczirbel.day11.day11a
import com.dominiczirbel.day11.day11b
import com.dominiczirbel.day12.day12a
import com.dominiczirbel.day2.day2a
import com.dominiczirbel.day2.day2b
import com.dominiczirbel.day3.day3a
import com.dominiczirbel.day3.day3b
import com.dominiczirbel.day4.day4a
import com.dominiczirbel.day4.day4b
import com.dominiczirbel.day5.day5a
import com.dominiczirbel.day5.day5b
import com.dominiczirbel.day6.day6a
import com.dominiczirbel.day6.day6b
import com.dominiczirbel.day7.day7a
import com.dominiczirbel.day7.day7b
import com.dominiczirbel.day8.day8a
import com.dominiczirbel.day8.day8b
import com.dominiczirbel.day9.day9a
import com.dominiczirbel.day9.day9b
import kotlinx.io.files.Path
import kotlin.time.measureTimedValue

internal val solutions = mapOf(
    "1a" to ::day1a,
    "1b" to ::day1b,
    "2a" to ::day2a,
    "2b" to ::day2b,
    "3a" to ::day3a,
    "3b" to ::day3b,
    "4a" to ::day4a,
    "4b" to ::day4b,
    "5a" to ::day5a,
    "5b" to ::day5b,
    "6a" to ::day6a,
    "6b" to { day6b(it) },
    "7a" to ::day7a,
    "7b" to ::day7b,
    "8a" to ::day8a,
    "8b" to ::day8b,
    "9a" to ::day9a,
    "9b" to ::day9b,
    "10a" to ::day10a,
    "10b" to ::day10b,
    "11a" to ::day11a,
    "11b" to ::day11b,
    "12a" to { day12a(it) },
)

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        for (id in solutions.keys) runDay(id)
    } else {
        runDay(args.first(), args.drop(1).toTypedArray())
    }
}

internal fun runDay(id: String, args: Array<String> = emptyArray()) {
    val solve = requireNotNull(solutions[id]) { "Unknown solution '$id'. Available: ${solutions.keys}" }
    val source = args.firstOrNull()?.let { Path(it).asSource() } ?: InputSource(day = id.dropLast(1).toInt())
    val (value, duration) = source.use { source ->
        measureTimedValue { solve(source) }
    }
    println("Day $id: $value ($duration)")
}
