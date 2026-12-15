/*
 * ConnectBot Terminal
 * SPDX-License-Identifier: Apache-2.0
 */
package org.connectbot.terminal

import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Draw programming ligatures (`->`, `=>`, `!=`, `<=`...) when the terminal's typeface has
 * them, as in Fira Code, JetBrains Mono or Cascadia Code. Off by default.
 *
 * Runs of plain ASCII in one style are then drawn as a whole, so the font's `calt` and `liga`
 * features apply. Each character keeps its own cell: a run is only drawn this way when its
 * width is exactly its number of cells, which holds for monospaced ligature fonts.
 */
val LocalTerminalLigatures = staticCompositionLocalOf { false }

/** Characters that start or end a ligature in common coding fonts. */
internal fun isLigatureChar(ch: Int): Boolean = when (ch.toChar()) {
    '!', '#', '$', '%', '&', '*', '+', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_', '{', '|', '}', '~' -> true
    else -> false
}
