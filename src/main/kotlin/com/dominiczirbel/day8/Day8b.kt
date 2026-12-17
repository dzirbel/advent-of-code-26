package com.dominiczirbel.day8

import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day8.txt" }
    val result = sourceOf(path).use { source -> day8b(source) }
    println(result)
}

fun day8b(source: Source): String {
    val input = Day8Input.from(source)
    return day8(input.copy(passwordStart = input.passwordStart + 100000000000000uL))
}
