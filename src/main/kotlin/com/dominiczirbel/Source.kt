package com.dominiczirbel

import kotlinx.io.*
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem

/** Returns a lazy, single-read [Sequence] of the remaining lines in this [Source]. */
fun Source.readLines(): Sequence<String> = generateSequence { readLine() }.constrainOnce()

/** Returns a buffered [Source] reading the file at this [Path]. */
@Throws(IOException::class)
fun Path.asSource(): Source = SystemFileSystem.source(this).buffered()

/** Returns a [Source] containing the UTF-8 encoding of this [String], for passing literal inputs in tests. */
fun String.asSource(): Source = Buffer().apply { writeString(this@asSource) }

fun InputSource(day: Int): Source = Path("inputs/day$day.txt").asSource()
