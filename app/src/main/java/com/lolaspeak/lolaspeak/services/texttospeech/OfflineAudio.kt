package com.lolaspeak.lolaspeak.services.texttospeech

import android.content.Context
import com.lolaspeak.lolaspeak.networking.OfflineMode
import java.lang.ref.WeakReference
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * The recorded voices of the content (phrases, words, dialog lines) are CDN URLs that cannot be played offline.
 * Offline the text is spoken by the on-device TTS (TextToSpeechService -> sherpa-onnx), cached as a WAV file.
 */
object OfflineAudio {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    /** True when [source] is a remote recording that the on-device voice has to replace. */
    fun replacesSource(source: String?, text: String?): Boolean =
        OfflineMode.enabled && !text.isNullOrBlank() && source != null && source.startsWith("http")

    /**
     * Calls [onReady] on the main thread with the audio to play: a local file with [text] spoken when [source] is
     * a remote recording offline, [source] itself otherwise (also when the voice could not be generated).
     */
    fun resolve(context: Context, source: String, text: String?, voice: String = "MALE", onReady: (String) -> Unit) {
        if (!replacesSource(source, text)) {
            onReady(source)
            return
        }
        val appContext = context.applicationContext
        scope.launch {
            val file = runCatching { TextToSpeechService(WeakReference(appContext)).getAudioFile(text.orEmpty(), voice) }
                .getOrNull()
            withContext(Dispatchers.Main) { onReady(file?.absolutePath ?: source) }
        }
    }
}
