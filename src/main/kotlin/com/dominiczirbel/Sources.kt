package com.dominiczirbel

import kotlinx.io.Source
import kotlinx.io.buffered
import kotlinx.io.files.Path
import kotlinx.io.files.SystemFileSystem
import kotlinx.io.readLine

/**
 * Opens a buffered [Source] reading the file at [path].
 */
fun sourceOf(path: String): Source = SystemFileSystem.source(Path(path)).buffered()

/**
 * Returns a lazy [Sequence] of the remaining lines in this [Source], consuming it as the sequence is iterated.
 *
 * The sequence can only be iterated once.
 */
fun Source.lineSequence(): Sequence<String> = generateSequence { readLine() }.constrainOnce()

/**
 * Reads all remaining lines in this [Source] into a [List].
 */
fun Source.readLines(): List<String> = lineSequence().toList()
