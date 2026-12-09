package com.lolaspeak.lolaspeak.modules.chatpractice.model

enum class ChatVoiceType {
    MALE,
    FEMALE
    ;

    fun getVoiceNames(): List<String> {
        return when (this) {
            MALE -> listOf("en-us-x-iol-local", "en-us-x-iom-local", "en-us-x-tpd-local")
            FEMALE -> listOf("en-us-x-iog-local", "en-us-x-iob-local", "en-us-x-tpc-local")
        }
    }

    companion object {
        const val DEFAULT_VOICE_NAME = "en-US-language"

        fun parse(value: String): ChatVoiceType {
            return when (value) {
                "FEMALE",
                "CORTNEY",
                "LOLA_SILKY",
                "LOLA_BUBBLY",
                "ELLEN",
                "MAE",
                "SASHA_SILKY",
                "SASHA_BUBBLY",
                -> FEMALE
                else -> MALE
            }
        }
    }
}
