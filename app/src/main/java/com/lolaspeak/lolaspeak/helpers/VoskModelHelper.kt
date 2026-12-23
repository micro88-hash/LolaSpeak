package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import org.vosk.Model
import java.io.File
import java.io.IOException
import java.util.concurrent.atomic.AtomicBoolean

/**
 * The Vosk recognition model (model-en-us/) is in the OBB: extracted once to filesDir (ObbAssets), then opened.
 * Loading takes a few seconds, so it runs on its own thread; the error callback is called on the main thread.
 */
object VoskModelHelper {
    private const val TAG = "LolaVosk"
    private const val MODEL_DIR = "model-en-us"

    @JvmField
    @Volatile
    var recognitionModel: Model? = null

    private val loading = AtomicBoolean(false)

    @JvmOverloads
    fun initModel(context: Context, onError: ((IOException) -> Unit)? = null) {
        if (recognitionModel != null || !loading.compareAndSet(false, true)) {
            return
        }
        val appContext = context.applicationContext
        Thread {
            try {
                val start = System.currentTimeMillis()
                val root = ObbAssets.ensureExtracted(appContext, "$MODEL_DIR/")
                recognitionModel = Model(File(root, MODEL_DIR).absolutePath)
                Log.d(TAG, "Vosk model loaded in ${System.currentTimeMillis() - start} ms")
            } catch (e: Exception) {
                Log.e(TAG, "Vosk model failed", e)
                val error = e as? IOException ?: IOException(e.message, e)
                Handler(Looper.getMainLooper()).post { onError?.invoke(error) }
            } finally {
                loading.set(false)
            }
        }.apply { name = "vosk-model"; start() }
    }
}
