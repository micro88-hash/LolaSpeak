package com.lolaspeak.lolaspeak.database.entity.practice

val List<WordIndex>.merged: List<WordIndex>
    get() {
        if (isEmpty()) return emptyList()
        val sorted = sortedBy { it.start }
        val result = ArrayList<WordIndex>()
        var current = sorted[0]
        for (i in 1 until size) {
            val next = sorted[i]
            if (current.end >= next.start) {
                current = WordIndex(current.start, maxOf(current.end, next.end))
            } else {
                result.add(current)
                current = next
            }
        }
        result.add(current)
        return result
    }
