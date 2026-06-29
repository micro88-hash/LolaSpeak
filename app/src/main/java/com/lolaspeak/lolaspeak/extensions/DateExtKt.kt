package com.lolaspeak.lolaspeak.extensions

import io.sentry.protocol.Device
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
fun isSameDay(date: Date, other: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    val calendar2: Calendar = Calendar.getInstance()
    calendar2.setTime(other)
    return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)
}

fun isToday(date: Date) {
    return isSameDay(date, Date())
}

fun isYesterday(date: Date) {
    return isSameDay(date, getDayBefore(Date()))
}

fun getDayBefore(date: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    calendar.add(6, -1)
    val time: Date = calendar.getTime()
    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)")
    return time
}

fun getTomorrow(date: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    calendar.add(6, 1)
    val time: Date = calendar.getTime()
    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)")
    return time
}

fun getNextMonday(date: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    calendar.set(11, 0)
    calendar.set(12, 0)
    calendar.set(13, 0)
    calendar.set(14, 0)
    val i: Int = (9 - calendar.get(7)) % 7
    calendar.add(6, i != 0 ? i : 7)
    val time: Date = calendar.getTime()
    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)")
    return time
}

fun getStartOfDay(date: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    calendar.set(11, 0)
    calendar.set(12, 0)
    calendar.set(13, 0)
    calendar.set(14, 0)
    val time: Date = calendar.getTime()
    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)")
    return time
}

fun getDayOfWeek(date: Date) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    return calendar.get(7)
}

fun toShortDateString(date: Date) {
    val format: String = SimpleDateFormat("yyyy-MM-dd").format(date)
    Intrinsics.checkNotNullExpressionValue(format, "format(...)")
    return format
}

fun plusDays(date: Date, i: Int) {
    val calendar: Calendar = Calendar.getInstance()
    calendar.setTime(date)
    calendar.add(5, i)
    val time: Date = calendar.getTime()
    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)")
    return time
}

fun toLocalizedFullDateString(date: Date, locale: Locale) {
    val format: String = SimpleDateFormat("d MMMM yyyy", locale).format(date)
    Intrinsics.checkNotNullExpressionValue(format, "format(...)")
    return format
}
