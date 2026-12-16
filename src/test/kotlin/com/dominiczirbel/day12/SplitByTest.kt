package com.dominiczirbel.day12

import kotlin.test.Test
import kotlin.test.assertEquals

class SplitByTest {
    @Test
    fun test() {
        assertEquals(
            listOf(listOf("a", "b", "c")),
            listOf("a", "b", "c").splitBy("").toList(),
        )

        assertEquals(
            listOf(listOf("a"), listOf("b"), listOf("c")),
            listOf("a", "", "b", "", "c").splitBy("").toList(),
        )

        assertEquals(
            listOf(listOf("a"), listOf("b"), listOf("c")),
            listOf("a", "", "", "b", "", "", "c").splitBy("", "").toList(),
        )

        assertEquals(
            listOf(listOf("a", "", "b"), listOf("c")),
            listOf("a", "", "b", "", "", "c").splitBy("", "").toList(),
        )

        assertEquals(
            listOf(listOf("a", "b"), listOf("c")),
            listOf("", "a", "b", "", "", "c", "").splitBy("").toList(),
        )
    }
}
