package com.lolaspeak.lolaspeak.modules.languages.helpers

import com.lolaspeak.lolaspeak.R

object UserLanguageHelper {
    const val ENG_LANG_CODE = "en"

    /**
     * The native (second) language is fixed: Korean. It is not asked ("What's your native language?" is never
     * shown) and cannot be changed or removed. Stored in app_state_info.second_language (BackendDatabase v17).
     */
    const val NATIVE_LANG_ID = 82
    const val NATIVE_LANG_CODE = "ko"
    const val NATIVE_LANG_NAME = "Korean"

    fun getIconResource(language: String): Int {
        return when (language) {
            "ar" -> R.drawable.flag_arabic
            "bg" -> R.drawable.flag_bulgaria
            "cs" -> R.drawable.flag_czech
            "de" -> R.drawable.flag_germany
            "el" -> R.drawable.flag_greece
            "es" -> R.drawable.flag_spain
            "fi" -> R.drawable.flag_finland
            "fr" -> R.drawable.flag_france
            "hi" -> R.drawable.flag_india
            "id" -> R.drawable.flag_indonesia
            "it" -> R.drawable.flag_italy
            // TODO: make flags to be normal
            "ja" -> R.drawable.flag_english
            "ko" -> R.drawable.flag_english
            "nb" -> R.drawable.flag_norway
            "nl" -> R.drawable.flag_dutch
            "pl" -> R.drawable.flag_poland
            "pt" -> R.drawable.flag_portugal
            "ru" -> R.drawable.flag_russia
            "sv" -> R.drawable.flag_sweden
            "tr" -> R.drawable.flag_turkey
            "uk" -> R.drawable.flag_ukraine
            "zh" -> R.drawable.flag_china
            "pt-BR" -> R.drawable.flag_brazil
            else -> R.drawable.flag_english
        }
    }
}
