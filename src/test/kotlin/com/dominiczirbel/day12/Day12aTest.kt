package com.dominiczirbel.day12

import com.dominiczirbel.InputSource
import com.dominiczirbel.KnownIssue
import com.dominiczirbel.asSource
import org.junit.experimental.categories.Category
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12aTest {

    private val exampleInput = """
        Room "T":

        92tt9
        2929t
        TTt2T
        ttt29
        99t9t

        ##.##
        ##..#
        ..#..
        #...#
        ##.##


        Room "t":

        t9tt9
        9t2tt
        t9t9t
        tt22t
        9tt29

        ##.##
        ##..#
        ..#..
        #..##
        ##.##


        Room "9":

        92229
        ttt9t
        t2ttt
        t9t29
        9tt9t

        ##.##
        ###.#
        ..#..
        #.###
        ##.##


        Room "2":

        92299
        222t2
        222t2
        9t222
        29229

        ##.##
        #..##
        ..#..
        ##..#
        ##.##
    """.trimIndent()

    private fun room(name: Char, template: List<String>, floor: List<String>): String =
        listOf("Room \"$name\":", template.joinToString("\n"), floor.joinToString("\n")).joinToString("\n\n")

    private val cross = listOf("##.##", "##.##", ".....", "##.##", "##.##")
    private val detour = listOf("##.##", "#...#", "..#..", "#####", "##.##")

    @Test
    fun example() {
        assertEquals(19472200, day12a(exampleInput.asSource()))
    }

    @Test
    fun solution() = assertEquals(941195205437408L, day12a(InputSource(day = 12)))

    @Test
    fun singleRoom() {
        val case = """
            Room "T":

            TTT
            TTT
            TTT

            #.#
            ...
            #.#
        """.trimIndent()

        assertEquals(2, day12a(case.asSource(), expansions = -1))
        assertEquals(8, day12a(case.asSource(), expansions = 0))
        assertEquals(26, day12a(case.asSource(), expansions = 1))
    }

    @Test
    fun partialExpansions() {
        assertEquals(6, day12a(exampleInput.asSource(), expansions = -1))
        assertEquals(40, day12a(exampleInput.asSource(), expansions = 0))
        assertEquals(222, day12a(exampleInput.asSource(), expansions = 1))
    }

    @Test
    fun cheapestEntranceCanBeInTheLastRowOfRooms() {
        // Only the bottom row permits a straight crossing. Every other row adds detours.
        val template = listOf("TTTTT", "TTTTT", "TTTTT", "TTTTT", "ttttt")
        val input = room('T', template, detour) + "\n\n\n" + room('t', template, cross)
        assertEquals(24L, day12a(input.asSource(), expansions = 0))
    }

    @Test
    fun crossingRequiresTwoTurnsAndExitingInADifferentRow() {
        // Only the middle two rows have horizontal passages. Each B pairs left with bottom
        // and top with right, so the path must go right 24 and down 5.
        val template = listOf("TTTTT", "TTTTT", "HHBTT", "TTBHH", "TTTTT")
        val vertical = listOf("##.##", "##.##", ".#.#.", "##.##", "##.##")
        val bends = listOf("##.##", "##..#", "..#..", "#..##", "##.##")
        val input = listOf(
            room('H', template, cross),
            room('T', template, vertical),
            room('B', template, bends),
        ).joinToString("\n\n\n")
        assertEquals(29L, day12a(input.asSource(), expansions = 0))
    }

    @Test
    fun alternatingRoomNamesSwitchTheFloorAtEachDepth() {
        val input = room('t', List(5) { "TTTTT" }, detour) + "\n\n\n" + room('T', List(5) { "ttttt" }, cross)
        // T expands to 5x5 copies of t, each adding two steps to a straight crossing.
        assertEquals(24L + 5 * 2, day12a(input.asSource(), expansions = 0))
        // One more expansion replaces every t with copies of T.
        assertEquals(124L, day12a(input.asSource(), expansions = 1))
    }

    @Test
    fun straightPathAcrossMoreThanIntMaxValueTiles() {
        // Only the central cross connects to neighboring rooms at each scale. W has four
        // isolated doorways. The full width is 11^(1 initial + 8 expansions + 1 mundane).
        val template = List(11) { if (it == 5) "TTTTTTTTTTT" else "WWWWWTWWWWW" }
        val floor = template.map { it.replace('W', '#').replace('T', '.') }
        val walls = List(11) { row ->
            when (row) {
                0, 10 -> "#####.#####"
                5 -> ".#########."
                else -> "###########"
            }
        }
        val input = room('T', template, floor) + "\n\n\n" + room('W', List(11) { "WWWWWWWWWWW" }, walls)
        assertEquals(25_937_424_600L, day12a(input.asSource()))
    }

    @Category(KnownIssue::class)
    @Test
    fun doorwaysCanAlignAwayFromTheCenter() {
        // Each outer wall has a single opening. The solver assumes all openings are centered.
        val floor = listOf("##.##", ".....", "##.##", "##.##", "##.##")
        val input = room('T', List(5) { "TTTTT" }, floor)
        assertEquals(24L, day12a(input.asSource(), expansions = 0))
    }
}
