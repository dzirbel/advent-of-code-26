package com.dominiczirbel.day10

// Both robots start at the left wall. Each lane continues the same distance past its shelter.
internal fun parallelLanes(near: Int, far: Int, extra: Int): String {
    val wall = "#".repeat(far + extra + 3)
    fun lane(distance: Int) = ("#@" + ".".repeat(distance - 1) + "S" + ".".repeat(extra)).padEnd(wall.length, '#')
    return listOf(wall, lane(near), wall, lane(far), wall).joinToString("\n")
}

// Each route must go down twice, cross six columns and go back up twice.
private val detour = """
    #########
    #@..#..S#
    #.#.#.#.#
    #.......#
    #########
""".trimIndent()

internal val repeatedDetours = List(19) { detour }.joinToString("\n\n")
