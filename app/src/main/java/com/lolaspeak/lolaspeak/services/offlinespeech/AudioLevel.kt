package com.lolaspeak.lolaspeak.services.offlinespeech

import kotlin.math.abs

/**
 * Microphones (emulators, cheap phones) often deliver a very quiet signal, which the offline recognizer reads as
 * "nothing said" and the pronunciation model scores low. Raises a quiet recording to a normal level; silence and
 * clipping-free loud audio are left as they are.
 */
object AudioLevel {

    private const val TARGET_PEAK = 0.5f
    private const val LOUD_ENOUGH = 0.08f
    private const val NOISE_FLOOR_PEAK = 0.004f
    private const val MAX_GAIN = 40f

    /** Peak is taken at the 99.9th percentile so one click does not stop a quiet voice from being raised. */
    fun normalize(samples: FloatArray): FloatArray {
        if (samples.isEmpty()) return samples
        val peak = robustPeak(samples)
        if (peak >= LOUD_ENOUGH || peak < NOISE_FLOOR_PEAK) return samples
        val gain = minOf(TARGET_PEAK / peak, MAX_GAIN)
        return FloatArray(samples.size) { (samples[it] * gain).coerceIn(-1f, 1f) }
    }

    private fun robustPeak(samples: FloatArray): Float {
        // histogram of |x| in 0.0005 steps (up to 1.0) is enough and avoids sorting a copy
        val bins = IntArray(2001)
        for (s in samples) bins[(minOf(abs(s), 1f) * 2000f).toInt()]++
        val skip = (samples.size * 0.001f).toInt()
        var seen = 0
        for (b in 2000 downTo 0) {
            seen += bins[b]
            if (seen > skip) return (b + 1) / 2000f
        }
        return 0f
    }
}
