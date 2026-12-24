package com.dominiczirbel.day9

internal val shiftedRing = """
    #####
    ##...
    ##.#.
    ##...
""".trimIndent()

// Removing any subset of the eight traces still admits the original perimeter loop.
internal val damagedPerimeters = (0 until 256).map { mask ->
    val traces = "F--7L--J"
    val tiles = CharArray(8) { i -> if (mask and (1 shl i) == 0) traces[i] else '.' }
    tiles.concatToString().chunked(4).joinToString("\n")
}
