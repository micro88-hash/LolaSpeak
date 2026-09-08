package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.TypeConverter

class WordsOffsetConverters {

    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        return value?.joinToString(",")
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        return value?.split(",") ?: emptyList()
    }
}