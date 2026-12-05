package com.dominiczirbel.day5

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day5.txt" }
    val result = Path(path).bufferedReader().use { reader -> day5a(reader) }
    println(result)
}

fun day5a(reader: Reader): Int {
    val buttons = reader.readText().split(' ').map { Day5Button.from(it) }

    val used = mutableSetOf<Int>()
    val frontier = mutableSetOf(0)

    repeat(3) {
        val next = buildSet {
            for (input in frontier) {
                for (button in buttons) {
                    button.apply(input)
                        .takeIf { it !in used }
                        ?.let { add(it) }
                }
            }
        }

        frontier.clear()
        frontier += next
        used += next
    }

    return used.sum()
}

sealed interface Day5Button {
    fun apply(input: Int): Int

    data class Append(val value: Int) : Day5Button {
        override fun apply(input: Int) = if (input == 0) value else (input.toString() + value).toInt()
    }

    data class Multiply(val value: Int) : Day5Button {
        override fun apply(input: Int) = input * value
    }

    data class Divide(val value: Int) : Day5Button {
        override fun apply(input: Int) = input / value
    }

    data class Replace(val from: Int, val to: Int) : Day5Button {
        private val fromChar = from.digitToChar()
        private val toChar = to.digitToChar()

        override fun apply(input: Int) = input.toString().replace(fromChar, toChar).toInt()
    }

    data object Octal : Day5Button {
        override fun apply(input: Int) = input.toString(radix = 8).toInt()
    }

    data object Backspace : Day5Button {
        override fun apply(input: Int) = if (input < 10) 0 else input.toString().dropLast(1).toInt()
    }

    companion object {
        fun from(text: String): Day5Button {
            val trimmed = text.trim().removeSurrounding(prefix = "[", suffix = "]")

            return when {
                trimmed[0] == '*' -> Multiply(value = trimmed.drop(1).toInt())
                trimmed[0] == '/' -> Divide(value = trimmed.drop(1).toInt())
                trimmed == "bksp" -> Backspace
                trimmed == "oct" -> Octal
                trimmed.length == 1 && trimmed[0].isDigit() -> Append(value = trimmed[0].digitToInt())
                trimmed.contains("->") -> {
                    val (a, b) = trimmed.split("->").map { it.toInt() }
                    Replace(a, b)
                }
                else -> error("unrecognized button $text")
            }
        }
    }
}
