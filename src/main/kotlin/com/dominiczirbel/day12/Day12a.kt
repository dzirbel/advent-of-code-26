package com.dominiczirbel.day12

import java.io.Reader
import kotlin.io.path.Path
import kotlin.io.path.bufferedReader

fun main(args: Array<String>) {
    val path = args.getOrElse(0) { "inputs/day12.txt" }
    val result = Path(path).bufferedReader().use { reader -> day12a(reader) }
    println(result)
}

fun day12a(reader: Reader, expansions: Int = 8): Long {
    val rooms: Map<Char, Room> = reader.readLines()
        .splitBy("", "")
        .map { split -> Room.parse(split) }
        .associateBy { it.name }
    val baseRoomSize = rooms.values.first().size

    var roomMap: Map<Char, List<Path>> = rooms.mapValues { (_, room) -> room.mundanePaths() }
    var roomSize = baseRoomSize

    repeat(expansions + 1) {
        val expanded = roomMap.mapValues { (room, _) ->
            rooms.getValue(room).expandedPaths(roomMap = roomMap, roomSize = roomSize)
        }
        roomSize *= baseRoomSize
        roomMap = expanded
    }

    return roomMap.getValue('T')
        .filter { path -> path.start.col == 0 && path.end.col == roomSize }
        .minOf { path -> path.distance - 1 }
}
