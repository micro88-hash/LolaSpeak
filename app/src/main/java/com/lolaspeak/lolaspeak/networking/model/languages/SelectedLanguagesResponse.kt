package com.lolaspeak.lolaspeak.networking.model.languages

import com.google.gson.annotations.SerializedName
class SelectedLanguagesResponse {
    private var xi: ,
    private val secondLanguage: UsersLanguage
    fun SelectedLanguagesResponse(usersLanguage: UsersLanguage, usersLanguage2: UsersLanguage): public {
        language = usersLanguage
        secondLanguage = usersLanguage2
    }
    fun getLanguage(): UsersLanguage {
        return language
    }
    fun getSecondLanguage(): UsersLanguage {
        return secondLanguage
    }
}
