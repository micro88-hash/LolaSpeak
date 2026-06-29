package com.lolaspeak.lolaspeak.extensions

import androidx.core.text.TextDirectionHeuristicsCompat
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.ListIterator
import java.util.Locale
import java.util.Map
import java.util.regex.Pattern
import kotlin.Pair
import kotlin.collections.CollectionsKt
import kotlin.collections.MapsKt
import kotlin.jvm.functions.Function1
import kotlin.sequences.SequencesKt
import kotlin.text.CharsKt
import kotlin.text.MatchResult
import kotlin.text.Regex
import kotlin.text.RegexOption
import kotlin.text.StringsKt
fun bestLevenshteinScore(str: String, list: List<String>) {
    Pair<Integer, Integer> pair = Pair<>(-1, -1)
    val it: Iterator<T> = list.iterator()
    val i: Int = 0
    while (it.hasNext()) {
    val i2: Int = i + 1
    val levenshteinDist: Int = levenshteinDist(str, (String) it.next())
    if (pair.getFirst().intValue() == -1 || levenshteinDist < pair.getSecond().intValue()) {
    pair = Pair<>(Integer.valueOf(i), Integer.valueOf(levenshteinDist))
    i = i2
    return pair
}

fun levenshteinDist(str: String, str2: String) {
    val length: Int = str.length()
    val length2: Int = str2.length()
    if (length == 0) {
    return length2
    val numArr: Array<Integer> = Integer[length]
    for (int i = 0 i < length i++) {
    numArr[i] = Integer.valueOf(i)
    val numArr2: Array<Integer> = Integer[length]
    for (int i2 = 0 i2 < length i2++) {
    numArr2[i2] = 0
    val i3: Int = 1
    while (i3 < length2) {
    numArr2[0] = Integer.valueOf(i3)
    for (int i4 = 1 i4 < length i4++) {
    val i5: Int = i4 - 1
    numArr2[i4] = Integer.valueOf(Math.min(Math.min(numArr[i4].intValue() + 1, numArr2[i5].intValue() + 1), numArr[i5].intValue() + (str.charAt(i5) == str2.charAt(i3 + (-1)) ? 0 : 1)))
    i3++
    val numArr3: Array<Integer> = numArr2
    numArr2 = numArr
    numArr = numArr3
    return numArr[length - 1].intValue()
}

fun getRecognizedWordsIndices(str: String, recognizedText: String, recognitionWords: Map<String, List<String>>) {
    List emptyList
    List emptyList2
    int i
    int length
    val arrayList: ArrayList = ArrayList()
    val locale: Locale = Locale.getDefault()
    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)")
    val lowerCase: String = recognizedText.toLowerCase(locale)
    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
    val i2: Int = 0
    val split: List<String> = Regex(" ").split(lowerCase, 0)
    val i3: Int = 1
    if (!split.isEmpty()) {
    val listIterator: ListIterator<String> = split.listIterator(split.size())
    while (listIterator.hasPrevious()) {
    if (listIterator.previous().length() != 0) {
    emptyList = take(split, listIterator.nextIndex() + 1)
    break
    emptyList = emptyList()
    val strArr: Array<String> = (String[]) emptyList.toArray(String[0])
    val locale2: Locale = Locale.getDefault()
    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)")
    val lowerCase2: String = str.toLowerCase(locale2)
    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)")
    val split2: List<String> = Regex(" ").split(Regex("’").replace(lowerCase2, "'"), 0)
    if (!split2.isEmpty()) {
    val listIterator2: ListIterator<String> = split2.listIterator(split2.size())
    while (listIterator2.hasPrevious()) {
    if (listIterator2.previous().length() != 0) {
    emptyList2 = take(split2, listIterator2.nextIndex() + 1)
    break
    emptyList2 = emptyList()
    val strArr2: Array<String> = (String[]) emptyList2.toArray(String[0])
    val arrayList2: ArrayList = ArrayList()
    val length2: Int = strArr.length
    val i4: Int = 0
    while (i4 < length2) {
    val compile: Pattern = Pattern.compile("(\\W|^)(" + strArr[i4] + ")(\\W|$)")
    val length3: Int = strArr2.length
    val i5: Int = i2
    val i6: Int = i5
    val i7: Int = i6
    while (i5 < length3) {
    if (i6 != 0 || arrayList2.contains(Integer.valueOf(i5))) {
    i = i3
    } else {
    i = i3
    val replace: String = Regex("[.,:?!]").replace(strArr2[i5], "")
    if (!compile.matcher(replace).matches()) {
    if (recognitionWords.containsKey(replace)) {
    val list: List<String> = recognitionWords.get(replace)
    if (list == null) {
    list = emptyList()
    val it: Iterator<String> = list.iterator()
    while (it.hasNext()) {
    if (compile.matcher(it.next()).matches()) {
    if (str.length() > strArr2[i5].length() + i7) {
    arrayList.add(WordIndex(i7, strArr2[i5].length() + i7 + 1))
    arrayList2.add(Integer.valueOf(i5))
    } else if (str.length() == strArr2[i5].length() + i7) {
    arrayList.add(WordIndex(i7, strArr2[i5].length() + i7))
    arrayList2.add(Integer.valueOf(i5))
    i6 = i
    if (i5 == 0) {
    length = strArr2[i5].length()
    } else {
    length = strArr2[i5].length() + 1
    i7 += length
    i5++
    i3 = i
    i4++
    i2 = 0
    return arrayList
}

fun getCleaned(str: String) {
    return trim((CharSequence) Regex("\\s{2,}").replace(replace$default(replace$default(replace$default(replace$default(str, "ˈ", "", false, 4, (Object) null), "ˌ", "", false, 4, (Object) null), "(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null), " ")).toString()
}

fun getWordIndices(str: String) {
    return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(Regex("\\b\\S+\\b"), str, 0, 2, null), Function1() {             override // kotlin.jvm.functions.Function1
    Object invoke(Object obj) {
    WordIndex wordIndices$lambda$0
    wordIndices$lambda$0 = StringExtKt.getWordIndices$lambda$0((MatchResult) obj)
    return wordIndices$lambda$0
    }))
}

fun getNoPunctuation(str: String) {
    return Regex("[\\p{Punct}&&[^']]").replace(str, "")
}

fun getNoLeadingArticles(str: String) {
    return Regex("^\\s*(a|an|the|to)\\s+", RegexOption.IGNORE_CASE).replaceFirst(str, "")
}

fun getCapitalizeFirstLetter(str: String) {
    if (str.length() <= 0) {
    return str
    val sb: StringBuilder = StringBuilder()
    val charAt: Char = str.charAt(0)
    val append: StringBuilder = sb.append((Object) (Character.isLowerCase(charAt) ? CharsKt.titlecase(charAt) : String.valueOf(charAt)))
    val substring: String = str.substring(1)
    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)")
    return append.append(substring).toString()
}

fun getWordsCount(str: String) {
    val split: List<String> = Regex("\\s+").split(trim((CharSequence) str).toString(), 0)
    val arrayList: ArrayList = ArrayList()
    for (Object obj : split) {
    if (((String) obj).length() > 0) {
    arrayList.add(obj)
    return arrayList.size()
}

fun getSplitInTwoLines(str: String) {
    val length: Int = str.length() / 2
    val str2: String = str
    int lastIndexOf$default = lastIndexOf$default((CharSequence) str2, ' ', length, false, 4, (Object) null)
    int indexOf$default = indexOf$default((CharSequence) str2, ' ', length, false, 4, (Object) null)
    if (lastIndexOf$default == -1 && indexOf$default == -1) {
    return str
    if (lastIndexOf$default == -1) {
    val substring: String = str.substring(0, indexOf$default)
    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)")
    val substring2: String = str.substring(indexOf$default + 1)
    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)")
    return substring + "\n" + substring2
    if (indexOf$default == -1) {
    val substring3: String = str.substring(0, lastIndexOf$default)
    Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)")
    val substring4: String = str.substring(lastIndexOf$default + 1)
    Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)")
    return substring3 + "\n" + substring4
    if (length - lastIndexOf$default < indexOf$default - length) {
    val substring5: String = str.substring(0, lastIndexOf$default)
    Intrinsics.checkNotNullExpressionValue(substring5, "substring(...)")
    val substring6: String = str.substring(lastIndexOf$default + 1)
    Intrinsics.checkNotNullExpressionValue(substring6, "substring(...)")
    return substring5 + "\n" + substring6
    val substring7: String = str.substring(0, indexOf$default)
    Intrinsics.checkNotNullExpressionValue(substring7, "substring(...)")
    val substring8: String = str.substring(indexOf$default + 1)
    Intrinsics.checkNotNullExpressionValue(substring8, "substring(...)")
    return substring7 + "\n" + substring8
}

fun isRtlText(str: String) {
    return TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL.isRtl(str, 0, str.length())
}
