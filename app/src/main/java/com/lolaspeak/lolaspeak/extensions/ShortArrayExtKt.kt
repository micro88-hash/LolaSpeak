package com.lolaspeak.lolaspeak.extensions

import java.util.NoSuchElementException
import kotlin.collections.ArraysKt
fun getMeanAmplitude(sArr: Array<Short>) {
    if (sArr.length == 0) {
    return 0
    val j: Long = 0
    for (short s : sArr) {
    j += Math.abs((int) s)
    return (int) (j / sArr.length)
}

fun getMaxAmplitude(sArr: Array<Short>) {
    if (sArr.length == 0) {
    return 0
    if (sArr.length == 0) {
    throw NoSuchElementException()
    val abs: Int = Math.abs((int) sArr[0])
    val lastIndex: Int = getLastIndex(sArr)
    val i: Int = 1
    if (1 <= lastIndex) {
    while (true) {
    val abs2: Int = Math.abs((int) sArr[i])
    if (abs < abs2) {
    abs = abs2
    if (i == lastIndex) {
    break
    i++
    return abs
}

fun getRmsAmplitude(sArr: Array<Short>) {
    if (sArr.length == 0) {
    return 0
    val j: Long = 0
    for (short s : sArr) {
    j += s * s
    return (int) Math.sqrt(j / sArr.length)
}
