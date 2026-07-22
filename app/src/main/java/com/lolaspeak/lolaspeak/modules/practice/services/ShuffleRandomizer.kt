package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import java.util.Arrays
import java.util.concurrent.ThreadLocalRandom

class ShuffleRandomizer {
    private val modes: List<PracticeMode> = Arrays.asList(
        PracticeMode.READ_SPEAK,
        PracticeMode.HIDDEN_WORDS,
        PracticeMode.LISTEN_SPEAK
    )
    private val arr: MutableList<PracticeMode> = ArrayList()

    init {
        arr.addAll(modes)
    }

    fun next(): PracticeMode {
        if (arr.isEmpty()) {
            arr.addAll(modes)
        }
        val index = ThreadLocalRandom.current().nextInt(0, arr.size)
        val mode = arr[index]
        arr.removeAt(index)
        return mode
    }
}
