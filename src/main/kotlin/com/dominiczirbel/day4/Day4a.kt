package com.dominiczirbel.day4

import com.dominiczirbel.readLines
import com.dominiczirbel.runDay
import kotlinx.io.Source

fun main(args: Array<String>) = runDay("4a", args)

fun day4a(source: Source): Int {
    return source.readLines().sumOf { line -> day4(line = line) }
}

fun day4(line: String): Int {
    for (len in 1 until line.length) {
        if (valid(line, len)) return len
    }
    return line.length
}

private fun valid(line: String, len: Int): Boolean {
    repeat(len) { i ->
        var char = line[i]
        for (j in i until line.length step len) {
            if (line[j] == '?') continue

            if (char == '?') {
                char = line[j]
            } else if (char != line[j]) {
                return false
            }
        }
    }
    return true
}
