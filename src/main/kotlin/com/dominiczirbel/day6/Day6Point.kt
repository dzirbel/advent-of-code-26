package com.dominiczirbel.day6

import kotlin.math.abs
import kotlin.math.max

typealias Day6Point = Pair<Int, Int>

fun Day6Point.manhattanDistance(point: Day6Point): Int {
    return abs(first - point.first) + abs(second - point.second)
}

fun Day6Point.chessboardDistance(point: Day6Point): Int {
    return max(abs(first - point.first), abs(second - point.second))
}

fun Day6Point.manhattanBall(distance: Int): Set<Day6Point> {
    return buildSet {
        for (x in -distance..distance) {
            val y = distance - abs(x)
            add(Pair(first + x, second + y))
            add(Pair(first + x, second - y))
        }
    }
}

fun Day6Point.chessboardBall(distance: Int): Set<Day6Point> {
    return buildSet {
        for (x in -distance..distance) {
            add(Pair(first + x, second + distance))
            add(Pair(first + x, second - distance))
            add(Pair(first + distance, second + x))
            add(Pair(first - distance, second + x))
        }
    }
}
