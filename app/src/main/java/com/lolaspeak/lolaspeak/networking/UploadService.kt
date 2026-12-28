package com.lolaspeak.lolaspeak.networking

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.io.File

object UploadService {

    /**
     * Offline mode: no Firebase Storage. The recording is kept on the device and its local path is returned,
     * so the caller saves the progress and can replay the audio exactly as with an uploaded URL.
     */
    private fun keepOnDevice(sourcePath: String, destinationPath: String): String? =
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

    suspend fun uploadFile(sourcePath: String, destinationPath: String): String? =
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) keepOnDevice(sourcePath, destinationPath) else
        try {
            val staging = FirebaseStorage.getInstance().reference.child(destinationPath)
            staging.putFile(Uri.fromFile(File(sourcePath))).await()
            staging.downloadUrl.await().toString()
        } catch (_: Exception) {
            null
        }
}
