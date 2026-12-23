package com.shubham.speakingclock.screen

import android.content.Context
import android.provider.Settings.System

/** Screen brightness of the phone. Needs "Modify system settings". */
object Brightness {
    private const val MANUAL = System.SCREEN_BRIGHTNESS_MODE_MANUAL

    fun allowed(c: Context) = System.canWrite(c)

    private fun raw(pct: Int) = (pct * 255 / 100).coerceIn(1, 255)

    /** Fixed brightness; automatic brightness goes off, or Android would change it again at once. */
    fun set(c: Context, pct: Int) = write(c, MANUAL, raw(pct))

    private fun write(c: Context, mode: Int, value: Int) {
        System.putInt(c.contentResolver, System.SCREEN_BRIGHTNESS_MODE, mode)
        System.putInt(c.contentResolver, System.SCREEN_BRIGHTNESS, value)
    }
}
