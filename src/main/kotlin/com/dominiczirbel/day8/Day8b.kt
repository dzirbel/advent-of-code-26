package com.dominiczirbel.day8

import com.dominiczirbel.runDay
import kotlinx.io.Source

fun main(args: Array<String>) = runDay("8b", args)

fun day8b(source: Source): String {
    val input = Day8Input.from(source)
    return day8(input.copy(passwordStart = input.passwordStart + 100000000000000uL))
}
