package com.lolaspeak.lolaspeak.networking

import java.io.File

object UploadService {

    /**
     * Offline app: there is no cloud storage. The recording is kept on the device and its local path is returned,
     * so the caller saves the progress and can replay the audio exactly as it would with an uploaded URL.
     */
    @Suppress("RedundantSuspendModifier")
    suspend fun uploadFile(sourcePath: String, destinationPath: String): String? =
        try {
            val target = File(
                com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.context().filesDir,
                "recordings/$destinationPath",
            )
            target.parentFile?.mkdirs()
            File(sourcePath).copyTo(target, overwrite = true)
            target.absolutePath
        } catch (_: Exception) {
            null
        }
}
