package com.dominiczirbel.day12

import java.util.*

data class Location(val row: Int, val col: Int) {
    operator fun plus(location: Location) = Location(row = row + location.row, col = col + location.col)
    override fun toString() = "($row,$col)"
}

data class Path(
    val start: Location,
    val end: Location,
    val distance: Long,
) {
    override fun toString() = "$start to $end [$distance]"
}

private enum class Edge { TOP, LEFT, BOTTOM, RIGHT }

private data class RoomGraph(
    val vertices: Set<Location>,
    val edges: Map<Location, Set<Pair<Location, Long>>>,
    private val size: Int,
) {
    val edgeVertices: List<Location> = vertices
        .filter { it.row == 0 || it.col == 0 || it.row == size || it.col == size }
}

class Room(
    val name: Char,
    val recursive: Array<CharArray>,
    val mundane: Array<BooleanArray>,
) {
    val size = recursive.size

    init {
        assert(size % 2 == 1)
        assert(recursive.all { it.size == size })
        assert(mundane.size == size)
        assert(mundane.all { it.size == size })
    }

    /** Runs brute-force BFS to find all [Path]s on the [mundane] room layout. */
    fun mundanePaths(): List<Path> {
        fun Edge.center(): Location {
            return when (this) {
                Edge.TOP -> Location(row = 0, col = size / 2)
                Edge.LEFT -> Location(row = size / 2, col = 0)
                Edge.BOTTOM -> Location(row = size - 1, col = size / 2)
                Edge.RIGHT -> Location(row = size / 2, col = size - 1)
            }
        }

        fun Location.adjustFor(edge: Edge): Location {
            return when (edge) {
                Edge.TOP -> this
                Edge.LEFT -> this
                Edge.BOTTOM -> this + Location(row = 1, col = 0)
                Edge.RIGHT -> this + Location(row = 0, col = 1)
            }
        }

        return buildList {
            for (startEdge in Edge.entries) {
                val start = startEdge.center()
                for (endEdge in Edge.entries) {
                    if (endEdge == startEdge) continue
                    val end = endEdge.center()
                    val distance = mundaneDistance(start, end)
                    if (distance != null) {
                        // place locations just beyond the right and bottom edges, so they overlap with the locations of
                        // neighboring rooms
                        add(
                            Path(
                                start = start.adjustFor(startEdge),
                                end = end.adjustFor(endEdge),
                                distance = distance + 1,
                            )
                        )
                    }
                }
            }
        }
    }

    /**
     * Given the [roomMap] providing paths within each sub-room (of [roomSize] width and height), finds the paths across
     * this room (i.e. the shortest distance between each pair of entrances and exits to the room).
     */
    fun expandedPaths(roomMap: Map<Char, List<Path>>, roomSize: Int): List<Path> {
        val graph = buildGraph(roomMap = roomMap, roomSize = roomSize)
        return graph.edgeVertices.flatMap { start -> expandedPaths(start = start, graph = graph) }
    }

    private fun buildGraph(roomMap: Map<Char, List<Path>>, roomSize: Int): RoomGraph {
        val vertices = mutableSetOf<Location>()
        val edges = mutableMapOf<Location, Set<Pair<Location, Long>>>()

        for (row in 0 until size) {
            for (col in 0 until size) {
                val paths = roomMap.getValue(recursive[row][col])
                val base = Location(row = row * roomSize, col = col * roomSize)

                for (path in paths) {
                    val start = base + path.start
                    val end = base + path.end
                    vertices.add(start)
                    vertices.add(end)

                    edges.compute(start) { _, set -> set.orEmpty().plus(Pair(end, path.distance)) }
                    edges.compute(end) { _, set -> set.orEmpty().plus(Pair(start, path.distance)) }
                }
            }
        }

        return RoomGraph(vertices = vertices, edges = edges, size = size * roomSize)
    }

    private fun expandedPaths(start: Location, graph: RoomGraph): List<Path> {
        val dist = mutableMapOf(start to 0L)
        val queue = PriorityQueue<Pair<Location, Long>>(Comparator.comparing { it.second })
        queue.add(start to 0L)

        while (queue.isNotEmpty()) {
            val (u, cachedDist) = queue.remove()
            if (dist.getValue(u) < cachedDist) continue

            for ((neighbor, distance) in graph.edges.getValue(u)) {
                val alt = dist.getValue(u) + distance
                if (alt < dist.getOrDefault(neighbor, Long.MAX_VALUE)) {
                    dist[neighbor] = alt
                    queue.add(neighbor to alt)
                }
            }
        }

        return graph.edgeVertices.mapNotNull { end ->
            if (end == start) {
                null
            } else {
                dist[end]?.let { distance ->
                    Path(start = start, end = end, distance = distance)
                }
            }
        }
    }

    private fun mundaneDistance(start: Location, goal: Location): Long? {
        var steps = 0L
        var frontier = mutableSetOf(start)
        val seen = mutableSetOf<Location>()
        while (frontier.isNotEmpty()) {
            if (goal in frontier) return steps
            steps++

            seen.addAll(frontier)
            frontier = frontier.flatMapTo(mutableSetOf()) { location ->
                val neighbors = mutableListOf<Location>()

                if (location.row > 0 && mundane[location.row - 1][location.col]) {
                    neighbors.add(location.copy(row = location.row - 1))
                }

                if (location.row < size - 1 && mundane[location.row + 1][location.col]) {
                    neighbors.add(location.copy(row = location.row + 1))
                }

                if (location.col > 0 && mundane[location.row][location.col - 1]) {
                    neighbors.add(location.copy(col = location.col - 1))
                }

                if (location.col < size - 1 && mundane[location.row][location.col + 1]) {
                    neighbors.add(location.copy(col = location.col + 1))
                }

                neighbors
            }
            frontier.removeAll(seen)
        }

        return null
    }

    companion object {
        private val nameRegex = """Room "([a-zA-Z0-9])":""".toRegex()

        fun parse(lines: List<String>): Room {
            val (header, recursive, mundane) = lines.splitBy("").toList()
            val name = requireNotNull(nameRegex.matchEntire(header.single())).groupValues[1].single()
            return Room(
                name = name,
                recursive = recursive.map { line -> line.toCharArray() }.toTypedArray(),
                mundane = mundane.map { line -> line.map { it == '.' }.toBooleanArray() }.toTypedArray(),
            )
        }
    }
}
