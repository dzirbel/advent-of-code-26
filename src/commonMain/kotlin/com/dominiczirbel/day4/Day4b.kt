package com.dominiczirbel.day4

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day4.txt" }
    val result = Path(path).bufferedReader().use { reader -> day4b(reader) }
    println(result)
}

fun day4b(reader: Reader): Int {
    return day4(reader.readLines().joinToString(separator = ""))
}
