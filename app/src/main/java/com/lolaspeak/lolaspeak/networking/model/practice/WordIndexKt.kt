package com.lolaspeak.lolaspeak.networking.model.practice

import java.util.ArrayList
import java.util.Comparator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.comparisons.ComparisonsKt
fun getMerged(list: List<WordIndex>) {
    if (list.isEmpty()) {
    return emptyList()
    val sortedWith: List = sortedWith(list, Comparator() {             /* JADX WARN: Multi-variable type inference failed */
    override // java.util.Comparator
    int compare(T t, T t2) {
    return ComparisonsKt.compareValues(Integer.valueOf(((WordIndex) t).getStart()), Integer.valueOf(((WordIndex) t2).getStart()))
    })
    val arrayList: ArrayList = ArrayList()
    val wordIndex: WordIndex = (WordIndex) sortedWith.get(0)
    val size: Int = list.size()
    for (int i = 1 i < size i++) {
    val wordIndex2: WordIndex = (WordIndex) sortedWith.get(i)
    if (wordIndex.getEnd() >= wordIndex2.getStart()) {
    wordIndex = WordIndex(wordIndex.getStart(), Math.max(wordIndex.getEnd(), wordIndex2.getEnd()))
    } else {
    arrayList.add(wordIndex)
    wordIndex = wordIndex2
    arrayList.add(wordIndex)
    return arrayList
}
