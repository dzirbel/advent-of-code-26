package com.dominiczirbel.day4

import com.dominiczirbel.readLines
import com.dominiczirbel.runDay
import kotlinx.io.Source

fun main(args: Array<String>) = runDay("4b", args)

fun day4b(source: Source): Int {
    return day4(source.readLines().joinToString(separator = ""))
}
