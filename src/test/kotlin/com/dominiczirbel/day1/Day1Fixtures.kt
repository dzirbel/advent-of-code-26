package com.dominiczirbel.day1

// Six IDs, with ties within each group but no tie across the cutoff.
internal const val tiedGroups = "61\n2\n13\n5\n61\n7\n2\n3\n13\n"

// The final 17 breaks a tie with 19 for third place. No trailing newline.
internal val closeCounts = listOf(
    7, 19, 3, 13, 2, 17,
    7, 19, 13, 2, 17,
    7, 19, 13, 17,
    7, 13,
    7, 13,
    7, 17,
)

internal val largeInventory = buildString {
    appendLine(1_000_003)
    appendLine(13)
    for (id in 20..1024) repeat(2) { appendLine(id) }
    repeat(255) { appendLine(5) }
    repeat(256) { appendLine(100_003) }
    repeat(257) { appendLine(11) }
    appendLine(17)
}
