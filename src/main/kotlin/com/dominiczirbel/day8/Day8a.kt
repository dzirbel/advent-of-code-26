package com.dominiczirbel.day8

import com.dominiczirbel.sourceOf
import kotlinx.io.Source

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day8.txt" }
    val result = sourceOf(path).use { source -> day8a(source) }
    println(result)
}

fun day8a(source: Source): String = day8(Day8Input.from(source))
