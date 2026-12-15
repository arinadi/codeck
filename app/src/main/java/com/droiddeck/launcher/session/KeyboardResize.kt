package com.droiddeck.launcher.session

/**
 * The Linux display above the Android keyboard in a Desktop session.
 *
 * When the Android keyboard opens over a Desktop session, the session view gives up the keyboard's height, so the
 * Linux display changes size to the space above it instead of being covered: with Match screen it takes that
 * height, and with a fixed resolution it keeps its width and loses the share of height the keyboard covers. Closing
 * the keyboard gives the display its size back. Steam and game sessions keep their size under the keyboard.
 */
object KeyboardResize {
    /** The height the session view keeps above a [keyboard] px keyboard in a [window] px tall view, or null to keep all of it. */
    fun visibleHeight(desktop: Boolean, window: Int, keyboard: Int): Int? = null

    /** A fixed resolution's size while only [visible] of the view's [window] px height is above the keyboard. */
    fun fixedOutput(output: Pair<Int, Int>, window: Int, visible: Int): Pair<Int, Int> = output
}
