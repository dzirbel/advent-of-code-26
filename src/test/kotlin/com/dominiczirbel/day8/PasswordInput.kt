package com.dominiczirbel.day8

import com.dominiczirbel.asSource

internal fun passwordInput(seed: String, start: Long, length: Int) = """
    Seed: $seed
    Password start: $start
    Password length: $length
""".trimIndent().asSource()
