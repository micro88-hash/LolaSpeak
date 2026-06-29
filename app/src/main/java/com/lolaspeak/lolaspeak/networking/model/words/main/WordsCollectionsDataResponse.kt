package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName
import java.util.List
class WordsCollectionsDataResponse {
    private var xi: ,
    private val userPacks: List<WordsUserPack>
    fun WordsCollectionsDataResponse(categories: List<WordsCategory>, userPacks: List<WordsUserPack>): public {
        categories = categories
        userPacks = userPacks
    }
    fun getCategories(): List<WordsCategory> {
        return categories
    }
    fun getUserPacks(): List<WordsUserPack> {
        return userPacks
    }
}
