package com.dominiczirbel.day4

import com.dominiczirbel.readLines
import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day4.txt" }
    val result = sourceOf(path).use { source -> day4b(source) }
    println(result)
}

fun day4b(source: Source): Int {
    return day4(source.readLines().joinToString(separator = ""))
}
