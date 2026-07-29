package com.lolaspeak.lolaspeak.extensions

import kotlin.math.abs
import kotlin.math.sqrt

val ShortArray.meanAmplitude: Int
    get() = if (isEmpty()) 0 else sumOf { abs(it.toInt()) } / size

val ShortArray.maxAmplitude: Int
    get() = if (isEmpty()) 0 else maxOf { abs(it.toInt()) }

val ShortArray.rmsAmplitude: Int
    get() = if (isEmpty()) 0 else sqrt(sumOf { it.toLong() * it } / size.toDouble()).toInt()