package com.lolaspeak.lolaspeak.extensions

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Insets
import android.graphics.Rect
import android.graphics.drawable.Drawable
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import android.util.DisplayMetrics
import android.util.Size
import android.view.WindowInsets
import android.view.WindowManager
import androidx.annotation.DrawableRes
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import kotlinx.coroutines.suspendCancellableCoroutine
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import kotlin.coroutines.resume

fun Context.readFileFromAssets(fileName: String): String? {
    try {
        val open: InputStream = this.assets.open(fileName)
        val buffer = ByteArray(open.available())
        open.read(buffer)
        open.close()
        return String(buffer, Charsets.UTF_8)
    } catch (ignore: IOException) {
        return null
    }
}

fun Context.getSafeScreenSize(): Size {
    val wm = this.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    if (Build.VERSION.SDK_INT >= 30) {
        val windowInsets: WindowInsets = wm.currentWindowMetrics.getWindowInsets()
        val insetsIgnoringVisibility: Insets =
            windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
        val visibleRect = androidx.core.graphics.Insets.of(
            insetsIgnoringVisibility.left,
            insetsIgnoringVisibility.top,
            insetsIgnoringVisibility.right,
            insetsIgnoringVisibility.bottom
        )
        val width: Int = visibleRect.right + visibleRect.left
        val height: Int = visibleRect.top + visibleRect.bottom
        val bounds: Rect = wm.currentWindowMetrics.bounds
        return Size(bounds.width() - width, bounds.height() - height)
    }
    val displayMetrics = DisplayMetrics()
    wm.defaultDisplay?.getMetrics(displayMetrics)
    return Size(displayMetrics.widthPixels, displayMetrics.heightPixels - getStatusBarHeight(this))
}

fun Context.getFullScreenSize(): Size {
    val wm: WindowManager = this.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    if (Build.VERSION.SDK_INT >= 30) {
        val bounds: Rect = wm.currentWindowMetrics.bounds
        return Size(bounds.width(), bounds.height())
    }
    val metrics = DisplayMetrics()
    wm.defaultDisplay?.getMetrics(metrics)
    return Size(metrics.widthPixels, metrics.heightPixels)
}

fun Context.getSystemInsets(): androidx.core.graphics.Insets {
    val windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager

    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        val windowInsets = windowManager.currentWindowMetrics.windowInsets
        val insets = windowInsets.getInsetsIgnoringVisibility(
            WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout()
        )

        androidx.core.graphics.Insets.of(insets.left, insets.top, insets.right, insets.bottom)
    } else {
        androidx.core.graphics.Insets.of(0, getStatusBarHeight(this), 0, getNavigationBarHeight(this))
    }
}

fun Context.isSmallScreen(): Boolean = this.resources.configuration.screenHeightDp < 720

private fun getStatusBarHeight(context: Context): Int {
    val identifier = context.resources.getIdentifier("status_bar_height", "dimen", "android")
    if (identifier > 0) {
        return context.resources.getDimensionPixelSize(identifier)
    }
    return 0
}

private fun getNavigationBarHeight(ctx: Context): Int {
    val identifier =
        ctx.resources.getIdentifier("navigation_bar_height", "dimen", "android")
    if (identifier > 0) {
        return ctx.resources.getDimensionPixelSize(identifier)
    }
    return 0
}

fun Context.copyRawFileToInternalStorage(id: Int, destinationPath: String): Boolean {
    try {
        this.resources.openRawResource(id).use { inputStream ->
            val outputStream = FileOutputStream(destinationPath)
            val buffer = ByteArray(1024)
            var bytesRead: Int
            while (inputStream.read(buffer).also { bytesRead = it } > 0) {
                outputStream.write(buffer, 0, bytesRead)
            }
            inputStream.close()
            outputStream.close()
            return true
        }

    } catch (e: IOException) {
        e.printStackTrace()
    }
    return false
}

fun Context.copyRawFileToFile(id: Int, destinationPath: String): Boolean {
    try {
        this.resources.openRawResource(id).use { inputStream ->
            FileOutputStream(destinationPath).use { outputStream ->
                inputStream.copyTo(outputStream, 0)
            }
        }
        return true
    } catch (ignore: IOException) {
        return false
    }
}

fun Context.openGooglePlayAppDetails() {
    openGooglePlayUri(this, "https://play.google.com/store/apps/details?id=$packageName".toUri())
}

fun Context.openGooglePlayStartScreen() {
    openGooglePlayUri(this, "https://play.google.com/store".toUri())
}

private fun openGooglePlayUri(context: Context, uri: Uri?) {
    try {
        val i = Intent("android.intent.action.VIEW")
        i.setData(uri)
        i.setPackage("com.android.vending")
        context.startActivity(i)
    } catch (ignore: Exception) {
        val i = Intent("android.intent.action.VIEW")
        i.setData(uri)
        context.startActivity(i)
    }
}


fun Context.isAppForeground(): Boolean {
    val processes = (this.getSystemService("activity") as ActivityManager).runningAppProcesses
    for (p in processes) {
        if (p.uid == this.applicationInfo.uid && p.importance == 100) {
            return true
        }
    }
    return false
}

fun Context.getBitmap(@DrawableRes drawableId: Int): Bitmap? {
    return AppCompatResources.getDrawable(this, drawableId)?.bitmap
}

fun Context.getDrawableFromUrl(url: String, callback: (Drawable?) -> Unit) {
    if (url.isEmpty() || com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(url)) {
        callback.invoke(null)   // no local file for this image
        return
    }
    Glide.with(this)
        .load(url)
        .into(object: CustomTarget<Drawable>() {
            override fun onResourceReady(
                resource: Drawable,
                transition: Transition<in Drawable>?
            ) {
                callback.invoke(resource)
            }

            override fun onLoadCleared(placeholder: Drawable?) {
                callback.invoke(null)
            }

            override fun onLoadFailed(errorDrawable: Drawable?) {
                callback.invoke(null)
            }
        })
}

fun Context.isMediaVolumeMuted(): Boolean {
    return (this.getSystemService("audio") as AudioManager)
        .getStreamVolume(3) == 0
}

suspend fun Context.getDrawableFromUrl(url: String): Drawable? =
    if (url.isEmpty() || com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(url)) null   // no local file
    else suspendCancellableCoroutine { cont ->

        val target = object : CustomTarget<Drawable>() {

            override fun onResourceReady(
                resource: Drawable,
                transition: Transition<in Drawable>?
            ) = cont.resume(resource)

            override fun onLoadCleared(placeholder: Drawable?) =
                cont.resume(null)

            override fun onLoadFailed(errorDrawable: Drawable?) =
                cont.resume(null)
        }

        Glide.with(this)
            .load(url)
            .into(target)

        cont.invokeOnCancellation {
            Glide.with(this).clear(target)
        }
    }

