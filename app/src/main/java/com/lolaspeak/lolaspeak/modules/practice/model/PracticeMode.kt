package com.lolaspeak.lolaspeak.modules.practice.model

import com.lolaspeak.lolaspeak.R

enum class PracticeMode {
    READ_SPEAK,
    LISTEN_SPEAK,
    HIDDEN_WORDS;

    fun backgroundResource(isActive: Boolean, isDark: Boolean): Int {
        return if (isActive) {
            R.drawable.button_mode_active
        } else {
            R.drawable.button_mode
        }
    }

    val modeIndex: Int
        get() = when (this) {
            READ_SPEAK -> 0
            LISTEN_SPEAK -> 1
            HIDDEN_WORDS -> 2
        }

    fun getStringResource(): Int {
        return when (this) {
            READ_SPEAK -> R.string.screen_practice_header_mode_read_and_speak
            LISTEN_SPEAK -> R.string.screen_practice_header_mode_listen_and_speak
            HIDDEN_WORDS -> R.string.screen_practice_header_mode_hidden_words
        }
    }

    fun imageResource(isActive: Boolean): Int {
        return when (this) {
            READ_SPEAK -> if (isActive) R.drawable.ic_read_speak_active else R.drawable.ic_read_speak
            LISTEN_SPEAK -> if (isActive) R.drawable.ic_listen_speak_active else R.drawable.ic_listen_speak
            HIDDEN_WORDS -> if (isActive) R.drawable.ic_hidden_words_active else R.drawable.ic_hidden_words
        }
    }

    companion object {
        @JvmStatic
        fun getItem(index: Int): PracticeMode {
            return when (index) {
                0 -> READ_SPEAK
                1 -> LISTEN_SPEAK
                else -> HIDDEN_WORDS
            }
        }
    }
}
