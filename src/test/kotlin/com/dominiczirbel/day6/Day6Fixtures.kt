package com.dominiczirbel.day6

// IDs run from 1 to 25 in row-major order.
internal val fiveByFiveGridInput = """
    1-2,6
    2-3,7
    3-4,8
    4-5,9
    5-10
    6-7,11
    7-8,12
    8-9,13
    9-10,14
    10-15
    11-12,16
    12-13,17
    13-14,18
    14-15,19
    15-20
    16-17,21
    17-18,22
    18-19,23
    19-20,24
    20-25
    21-22
    22-23
    23-24
    24-25
""".trimIndent()

/** Given a known layout in row-major order, list each wire once, pointing left or up. */
internal fun wiring(width: Int, ids: List<Int>): String = buildList {
    for (i in ids.indices) {
        if (i % width > 0) add("${ids[i]}-${ids[i - 1]}")
        if (i >= width) add("${ids[i]}-${ids[i - width]}")
    }
}.joinToString("\n")
