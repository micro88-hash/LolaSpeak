package com.lolaspeak.lolaspeak.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DateConverter {
    private val f = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US)
    /*
    init {
        f.timeZone = TimeZone.getTimeZone("UTC")
    }
    */


    @TypeConverter
    fun fromDate(date: Date?): String? {
        return date?.let { f.format(it) }
    }


    @TypeConverter
    fun toDate(value: String?): Date? {
        return value?.let { f.parse(it) }
    }
}
