package com.lolaspeak.lolaspeak.modules.shareimage.interactor

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.ReturnCode
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.copyRawFileToInternalStorage
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenterInput
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import okhttp3.OkHttpClient
import okhttp3.Request
import okio.buffer
import okio.sink

private const val ASSET_URI_PREFIX = "file:///android_asset/"

class ShareImageInteractor(
    private val presenter: ShareImagePresenterInput,
    private val imageUrl: String,
    private val streakCount: String
) : ShareImageInteractorInput, CoroutineScope by MainScope() {

    private var imageUri: Uri? = null

    override fun initialize(context: Context) {
        launch(Dispatchers.IO) {
            if (imageUrl.isNotEmpty()) {
                imageUri = downloadImage(context, imageUrl)
                val uri = imageUri
                if (uri != null) {
                    withContext(Dispatchers.Main) {
                        presenter.presentImage(uri)
                    }
                } else {
                    close()
                }
            } else if (streakCount.isNotEmpty()) {
                val resultFile = File(context.filesDir, "achievement.jpg")
                resultFile.deleteOnExit()
                val fontFile = File.createTempFile("sfpro", ".ttf")
                fontFile.deleteOnExit()
                val imageFile = File.createTempFile("template_image", ".jpg")
                imageFile.deleteOnExit()

                val fontFileResult = context.copyRawFileToInternalStorage(
                    R.raw.sfpro_text_bold,
                    fontFile.absolutePath
                )
                val imageFileResult = context.copyRawFileToInternalStorage(
                    R.raw.streak_image,
                    imageFile.absolutePath
                )

                if (fontFileResult && imageFileResult) {
                    val exe =
                        "-i ${imageFile.absolutePath} -vf drawtext=text='$streakCount':fontfile=${fontFile.absolutePath}:fontcolor=white:fontsize=168:x=72:y=210: -y ${resultFile.absolutePath}"
                    val session = FFmpegKit.execute(exe)
                    if (ReturnCode.isSuccess(session.returnCode)) {
                        try {
                            val uri = FileProvider.getUriForFile(
                                context,
                                context.packageName,
                                resultFile
                            )
                            imageUri = uri
                            withContext(Dispatchers.Main) {
                                presenter.presentImage(uri)
                            }
                        } catch (_: Exception) {
                            close()
                        }
                    } else {
                        close()
                    }
                } else {
                    close()
                }
            } else {
                close()
            }
        }
    }

    override fun requestShareImage() {
        imageUri?.let { presenter.presentShareImage(it) }
    }

    private fun downloadImage(context: Context, imageUrl: String): Uri? {
        return try {
            val file = File(context.filesDir, "achievement.webp")
            file.deleteOnExit()
            if (imageUrl.startsWith(ASSET_URI_PREFIX)) {
                // Bundled achievement image (assets/achievements/...): copy it instead of downloading.
                ObbAssets.open(context, imageUrl.removePrefix(ASSET_URI_PREFIX)).use { input ->
                    file.outputStream().use { output -> input.copyTo(output) }
                }
                return FileProvider.getUriForFile(context, context.packageName, file)
            }
            val client = OkHttpClient()
            val request = Request.Builder().url(imageUrl).build()
            val body = client.newCall(request).execute().body
            if (body != null) {
                body.source().use { source ->
                    file.sink().buffer().use { sink ->
                        sink.writeAll(source)
                    }
                }
            }
            FileProvider.getUriForFile(context, context.packageName, file)
        } catch (_: Exception) {
            null
        }
    }

    override fun close() {
        presenter.close()
    }
}
