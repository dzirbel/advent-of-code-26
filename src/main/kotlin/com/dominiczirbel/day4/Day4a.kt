package com.dominiczirbel.day4

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day4.txt" }
    val result = Path(path).bufferedReader().use { reader -> day4a(reader) }
    println(result)
}

fun day4a(reader: Reader): Int {
    return reader.readLines().sumOf { line -> day4(line = line) }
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
