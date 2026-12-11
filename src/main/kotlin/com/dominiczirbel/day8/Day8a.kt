package com.dominiczirbel.day8

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day8.txt" }
    val result = Path(path).bufferedReader().use { reader -> day8a(reader) }
    println(result)
}

fun day8a(reader: Reader): String = day8(Day8Input.from(reader))
