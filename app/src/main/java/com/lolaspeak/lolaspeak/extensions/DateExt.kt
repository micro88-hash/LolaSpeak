package com.lolaspeak.lolaspeak.extensions

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun Date.isSameDay(other: Date): Boolean {
    val day1 = Calendar.getInstance().apply { time = this@isSameDay }
    val day2 = Calendar.getInstance().apply { time = other }
    return day1.get(Calendar.YEAR) == day2.get(Calendar.YEAR) &&
            day1.get(Calendar.DAY_OF_YEAR) == day2.get(Calendar.DAY_OF_YEAR)
}

val Date.isToday: Boolean
    get() = isSameDay(Date())

val Date.isYesterday: Boolean
    get() = isSameDay(Date().dayBefore)

val Date.dayBefore: Date
    get() = Calendar.getInstance().apply {
        time = this@dayBefore
        add(Calendar.DAY_OF_YEAR, -1)
    }.time

val Date.tomorrow: Date
    get() = Calendar.getInstance().apply {
        time = this@tomorrow
        add(Calendar.DAY_OF_YEAR, 1)
    }.time

val Date.nextMonday: Date
    get() = Calendar.getInstance().apply {
        time = this@nextMonday
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
        val daysUntilMonday = (9 - get(Calendar.DAY_OF_WEEK)) % 7
        add(Calendar.DAY_OF_YEAR, if (daysUntilMonday != 0) daysUntilMonday else 7)
    }.time

val Date.startOfDay: Date
    get() = Calendar.getInstance().apply {
        time = this@startOfDay
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.time

val Date.dayOfWeek: Int
    get() = Calendar.getInstance().apply { time = this@dayOfWeek }
        .get(Calendar.DAY_OF_WEEK)

fun Date.toShortDateString(): String = SimpleDateFormat("yyyy-MM-dd").format(this)
fun Date.toFullDateString(): String = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).format(this)

fun Date.plusDays(days: Int): Date = Calendar.getInstance().apply {
    time = this@plusDays
    add(Calendar.DATE, days)
}.time

fun Date.toLocalizedFullDateString(locale: Locale = Locale.getDefault()): String =
    SimpleDateFormat("d MMMM yyyy", locale).format(this)