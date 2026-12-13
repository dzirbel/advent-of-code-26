package com.dominiczirbel.day9

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day9.txt" }
    val result = Path(path).bufferedReader().use { reader -> day9b(reader) }
    println(result)
}

fun day9b(reader: Reader): ULong {
    val lines = reader.readLines()
    val board: Array<Array<Set<Char>>> = Array(lines.size) { i ->
        lines[i]
            .map { char -> if (char == '.') setOf('-', '|', 'F', '7', 'L', 'J') else setOf(char) }
            .toTypedArray()
    }

    val totalValid = board.sumOf { row ->
        row.count { '#' !in it }
    }

    val solution = checkNotNull(iterate(board, totalValid)) { "unable to solve" }

    var total = 0uL
    for (row in solution.indices) {
        for (col in solution[row].indices) {
            val factor = 1 + row + (1000 * col)
            val cost = when (val trace = solution[row][col].single()) {
                '|' -> 2
                '-' -> 3
                'F' -> 5
                '7' -> 7
                'L' -> 11
                'J' -> 13
                '#' -> 0
                else -> error("invalid character $trace")
            }

            total += factor.toULong() * cost.toULong()
        }
    }
    return total
}

private val downConnectors = setOf('|', 'F', '7')
private val upConnectors = setOf('|', 'L', 'J')
private val rightConnectors = setOf('-', 'F', 'L')
private val leftConnectors = setOf('-', '7', 'J')

private data class Location(val row: Int, val col: Int)

private enum class Direction { UP, DOWN, RIGHT, LEFT }

private fun iterate(board: Array<Array<Set<Char>>>, totalValid: Int): Array<Array<Set<Char>>>? {
    while (true) {
        var changed = false
        var done = true
        for (row in board.indices) {
            for (col in board[row].indices) {
                if (board[row][col].size > 1) {
                    done = false

                    val above = if (row > 0) board[row - 1][col] else setOf('#')
                    val below = if (row < board.lastIndex) board[row + 1][col] else setOf('#')
                    val left = if (col > 0) board[row][col - 1] else setOf('#')
                    val right = if (col < board[row].lastIndex) board[row][col + 1] else setOf('#')

                    val upForced = above.all { it in downConnectors }
                    val upAllowed = upForced || above.any { it in downConnectors }
                    val downForced = below.all { it in upConnectors }
                    val downAllowed = downForced || below.any { it in upConnectors }
                    val rightForced = right.all { it in leftConnectors }
                    val rightAllowed = rightForced || right.any { it in leftConnectors }
                    val leftForced = left.all { it in rightConnectors }
                    val leftAllowed = leftForced || left.any { it in rightConnectors }

                    val forced = listOf(upForced, downForced, rightForced, leftForced).count { it }
                    val allowed = listOf(upAllowed, downAllowed, rightAllowed, leftAllowed).count { it }

                    if (forced > 2 || allowed < 2) return null

                    val location = Location(row = row, col = col)
                    val new = if (forced == 2) {
                        when {
                            upForced && downForced -> setOf('|')
                            upForced && rightForced -> setOf('L')
                            upForced && leftForced -> setOf('J')
                            downForced && rightForced -> setOf('F')
                            downForced && leftForced -> setOf('7')
                            rightForced && leftForced -> setOf('-')
                            else -> return null
                        }
                    } else {
                        buildSet {
                            if (upAllowed && downAllowed && !rightForced && !leftForced) add('|')
                            if (upAllowed && rightAllowed && !leftForced && !downForced) add('L')
                            if (upAllowed && leftAllowed && !rightForced && !downForced) add('J')
                            if (downAllowed && rightAllowed && !upForced && !leftForced) add('F')
                            if (downAllowed && leftAllowed && !upForced && !rightForced) add('7')
                            if (rightAllowed && leftAllowed && !upForced && !downForced) add('-')
                        }
                    }
                        .filterTo(mutableSetOf()) { char ->
                            val cycle = createsCycle(board, location, char)
                            cycle == null || cycle == totalValid
                        }

                    if (new.isEmpty()) return null

                    if (new != board[row][col]) {
                        board[row][col] = new
                        changed = true
                    }
                }
            }
        }
        if (done) return board
        if (!changed) break
    }

    for (row in board.indices) {
        for (col in board[row].indices) {
            val options = board[row][col]
            if (options.size > 1) {
                return options.firstNotNullOfOrNull { char ->
                    val modified = Array(board.size) { r ->
                        Array(board[row].size) { c ->
                            if (r == row && c == col) setOf(char) else board[r][c]
                        }
                    }

                    iterate(modified, totalValid = totalValid)
                }
            }
        }
    }

    error("impossible")
}

// checks if inserting char at location creates a cycle back to location, returning its length if so
private fun createsCycle(board: Array<Array<Set<Char>>>, location: Location, char: Char): Int? {
    val start = location

    var count = 0
    var location = start
    var direction = when (char) {
        '|', 'F' -> Direction.UP
        '-', '7', 'J' -> Direction.RIGHT
        'L' -> Direction.LEFT
        else -> error("invalid char")
    }
    while (true) {
        val char = if (location == start) {
            char
        } else {
            board[location.row][location.col].singleOrNull() ?: return null
        }
        val next = move(char, location, direction)

        count++
        location = next.second
        direction = next.first
        if (location == start) return count
    }
}

// determine the new location and direction when moving at location in the given direction
// null if it cannot be determined (multiple options at the current location)
private fun move(char: Char, location: Location, direction: Direction): Pair<Direction, Location> {
    val newDirection = when (char) {
        '|' -> when (direction) {
            Direction.UP -> Direction.UP
            Direction.DOWN -> Direction.DOWN
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        '-' -> when (direction) {
            Direction.RIGHT -> Direction.RIGHT
            Direction.LEFT -> Direction.LEFT
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        'L' -> when (direction) {
            Direction.DOWN -> Direction.RIGHT
            Direction.LEFT -> Direction.UP
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        'J' -> when (direction) {
            Direction.DOWN -> Direction.LEFT
            Direction.RIGHT -> Direction.UP
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        'F' -> when (direction) {
            Direction.UP -> Direction.RIGHT
            Direction.LEFT -> Direction.DOWN
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        '7' -> when (direction) {
            Direction.UP -> Direction.LEFT
            Direction.RIGHT -> Direction.DOWN
            else -> error("invalid direction: $direction at row ${location.row}, col ${location.col} for $char")
        }

        else -> error("invalid character")
    }

    val newLocation = when (newDirection) {
        Direction.UP -> location.copy(row = location.row - 1)
        Direction.DOWN -> location.copy(row = location.row + 1)
        Direction.RIGHT -> location.copy(col = location.col + 1)
        Direction.LEFT -> location.copy(col = location.col - 1)
    }

    return Pair(newDirection, newLocation)
}
