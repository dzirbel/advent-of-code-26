package com.dominiczirbel.day5

import com.dominiczirbel.day5.Day5Button.*

sealed interface Day5Button {
    fun apply(input: Int): Int

    data class Append(val value: Int) : Day5Button {
        override fun apply(input: Int) = if (input == 0) value else (input * 10) + value
    }

    data class Multiply(val value: Int) : Day5Button {
        override fun apply(input: Int) = input * value
    }

    data class Divide(val value: Int) : Day5Button {
        override fun apply(input: Int) = input / value
    }

    data class Replace(val from: String, val to: String) : Day5Button {
        override fun apply(input: Int) = input.toString().replace(from, to).toInt()
    }

    data object Octal : Day5Button {
        override fun apply(input: Int) = input.toString(radix = 8).toInt()
    }

    data object Backspace : Day5Button {
        override fun apply(input: Int) = input / 10
    }
}

fun Day5Button(text: String): Day5Button {
    val trimmed = text.trim().removeSurrounding(prefix = "[", suffix = "]")

    return when {
        trimmed[0] == '*' -> Multiply(value = trimmed.drop(1).toInt())
        trimmed[0] == '/' -> Divide(value = trimmed.drop(1).toInt())
        trimmed == "bksp" -> Backspace
        trimmed == "oct" -> Octal
        trimmed.length == 1 -> Append(value = trimmed.toInt())
        trimmed.contains("->") -> trimmed.split("->").let { (a, b) -> Replace(a, b) }
        else -> error("unrecognized button $text")
    }
}
