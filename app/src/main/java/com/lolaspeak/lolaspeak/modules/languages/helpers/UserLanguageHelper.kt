package com.lolaspeak.lolaspeak.modules.languages.helpers

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage

object UserLanguageHelper {
    const val ENG_LANG_CODE = "en"
    const val OTHER_LANG_ID = -1

    fun createListItem(model: UsersLanguage, currentLanguage: String): FirstLaunchListItem {
        return FirstLaunchListItem(
            id = model.id,
            value = model.iso,
            label = model.name ?: "",
            labelResource = 0,
            selected = model.iso == currentLanguage,
            iconUrl = "",
            iconResource = getIconResource(model.iso)
        )
    }

    fun createOtherLanguageItem(selected: Boolean): FirstLaunchListItem {
        return FirstLaunchListItem(
            id = OTHER_LANG_ID,
            value = "",
            label = "",
            labelResource = R.string.screen_language_other_language,
            selected = selected,
            iconUrl = "",
            iconResource = R.drawable.flag_other
        )
    }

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
