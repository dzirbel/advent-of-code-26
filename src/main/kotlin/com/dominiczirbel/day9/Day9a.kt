package com.dominiczirbel.day9

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day9.txt" }
    val result = Path(path).bufferedReader().use { reader -> day9a(reader) }
    println(result)
}

fun day9a(reader: Reader): ULong {
    val lines = reader.readLines()
    val board: Array<CharArray> = Array(lines.size) { lines[it].toCharArray() }

    val downConnectors = setOf('|', 'F', '7')
    val upConnectors = setOf('|', 'L', 'J')
    val rightConnectors = setOf('-', 'F', 'L')
    val leftConnectors = setOf('-', '7', 'J')

    while (true) {
        var changed = false
        for (row in board.indices) {
            for (col in board[row].indices) {
                val trace = board[row][col]
                if (trace == '.') {
                    val above = if (row > 0) board[row - 1][col] else '#'
                    val below = if (row < board.lastIndex) board[row + 1][col] else '#'
                    val left = if (col > 0) board[row][col - 1] else '#'
                    val right = if (col < board[row].lastIndex) board[row][col + 1] else '#'

                    val upForced = above in downConnectors
                    val upAllowed = upForced || above == '.'
                    val downForced = below in upConnectors
                    val downAllowed = downForced || below == '.'
                    val rightForced = right in leftConnectors
                    val rightAllowed = rightForced || right == '.'
                    val leftForced = left in rightConnectors
                    val leftAllowed = leftForced || left == '.'

                    val forced = listOf(upForced, downForced, rightForced, leftForced).count { it }
                    val allowed = listOf(upAllowed, downAllowed, rightAllowed, leftAllowed).count { it }

                    if (forced == 2) {
                        board[row][col] = when {
                            upForced && downForced -> '|'
                            upForced && rightForced -> 'L'
                            upForced && leftForced -> 'J'
                            downForced && rightForced -> 'F'
                            downForced && leftForced -> '7'
                            rightForced && leftForced -> '-'
                            else -> error("impossible")
                        }

                        changed = true
                    } else if (allowed == 2) {
                        board[row][col] = when {
                            upAllowed && downAllowed -> '|'
                            upAllowed && rightAllowed -> 'L'
                            upAllowed && leftAllowed -> 'J'
                            downAllowed && rightAllowed -> 'F'
                            downAllowed && leftAllowed -> '7'
                            rightAllowed && leftAllowed -> '-'
                            else -> error("impossible")
                        }

                        changed = true
                    }
                }
            }
        }

        if (!changed) break
    }

    var total = 0uL
    for (row in board.indices) {
        for (col in board[row].indices) {
            val factor = 1 + row + (1000 * col)
            val cost = when (val trace = board[row][col]) {
                '|' -> 2
                '-' -> 3
                'F' -> 5
                '7' -> 7
                'L' -> 11
                'J' -> 13
                '#', '.' -> 0
                else -> error("invalid character $trace")
            }

            total += factor.toULong() * cost.toULong()
        }
    }

    return total
}
