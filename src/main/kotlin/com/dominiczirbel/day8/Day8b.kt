package com.dominiczirbel.day8

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day8.txt" }
    val result = Path(path).bufferedReader().use { reader -> day8b(reader) }
    println(result)
}

fun day8b(reader: Reader): String {
    val input = Day8Input.from(reader)
    return day8(input.copy(passwordStart = input.passwordStart + 100000000000000uL))
}
