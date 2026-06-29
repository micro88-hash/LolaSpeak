package com.lolaspeak.lolaspeak.helpers

import java.text.SimpleDateFormat
import java.util.Date
object DateParser {
    private var xi: ,
    fun DateParser(): private {

    }
    fun getDateFormat(): SimpleDateFormat {
        return dateFormat
    }
    fun fromShortDateString(fromStr: String): Date {
        try {
        return dateFormat.parse(fromStr)
        } catch (Exception unused) {
        return null
    }
}
