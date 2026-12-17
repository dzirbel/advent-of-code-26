package com.dominiczirbel

import kotlinx.io.Buffer
import kotlinx.io.Source
import kotlinx.io.writeString

/**
 * Returns a [Source] containing the UTF-8 encoding of [text], for passing literal inputs in tests.
 */
fun sourceOfText(text: String): Source = Buffer().apply { writeString(text) }
