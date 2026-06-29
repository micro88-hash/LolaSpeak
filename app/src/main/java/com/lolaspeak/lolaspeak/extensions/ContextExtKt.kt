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
import android.view.Display
import android.view.WindowInsets
import android.view.WindowManager
import android.view.WindowMetrics
import androidx.appcompat.content.res.AppCompatResources
import androidx.media3.common.MimeTypes
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.facebook.share.internal.ShareConstants
import com.sun.jna.Callback
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.util.List
import kotlin.Result
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.io.ByteStreamsKt
import kotlin.io.CloseableKt
import kotlin.jvm.functions.Function1
import kotlin.text.Charsets
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
fun readFileFromAssets(context: Context, fileName: String) {
    try {
    val open: InputStream = context.getAssets().open(fileName)
    Intrinsics.checkNotNullExpressionValue(open, "open(...)")
    val bArr: Array<Byte> = byte[open.available()]
    open.read(bArr)
    open.close()
    return String(bArr, Charsets.UTF_8)
    } catch (IOException unused) {
    return null
}

fun getSafeScreenSize(context: Context) {
    val systemService: Any = context.getSystemService("window")
    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager")
    val windowManager: WindowManager = (WindowManager) systemService
    if (Build.VERSION.SDK_INT >= 30) {
    val currentWindowMetrics: WindowMetrics = windowManager.getCurrentWindowMetrics()
    Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)")
    val windowInsets: WindowInsets = currentWindowMetrics.getWindowInsets()
    Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)")
    val insetsIgnoringVisibility: Insets = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout())
    Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)")
    val of: Insets = androidx.core.graphics.Insets.of(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, insetsIgnoringVisibility.bottom)
    Intrinsics.checkNotNullExpressionValue(of, "of(...)")
    val i: Int = of.right + of.left
    val i2: Int = of.top + of.bottom
    val bounds: Rect = currentWindowMetrics.getBounds()
    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)")
    return Size(bounds.width() - i, bounds.height() - i2)
    val displayMetrics: DisplayMetrics = DisplayMetrics()
    val defaultDisplay: Display = windowManager.getDefaultDisplay()
    if (defaultDisplay != null) {
    defaultDisplay.getMetrics(displayMetrics)
    return Size(displayMetrics.widthPixels, displayMetrics.heightPixels - getStatusBarHeight(context))
}

fun getFullScreenSize(context: Context) {
    val systemService: Any = context.getSystemService("window")
    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager")
    val windowManager: WindowManager = (WindowManager) systemService
    if (Build.VERSION.SDK_INT >= 30) {
    val currentWindowMetrics: WindowMetrics = windowManager.getCurrentWindowMetrics()
    Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)")
    val bounds: Rect = currentWindowMetrics.getBounds()
    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)")
    return Size(bounds.width(), bounds.height())
    val displayMetrics: DisplayMetrics = DisplayMetrics()
    val defaultDisplay: Display = windowManager.getDefaultDisplay()
    if (defaultDisplay != null) {
    defaultDisplay.getMetrics(displayMetrics)
    return Size(displayMetrics.widthPixels, displayMetrics.heightPixels)
}

fun isSmallScreen(context: Context) {
    return context.getResources().getConfiguration().screenHeightDp < 720
}

fun copyRawFileToInternalStorage(context: Context, i: Int, destinationPath: String) {
    try {
    val openRawResource: InputStream = context.getResources().openRawResource(i)
    Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)")
    val fileOutputStream: FileOutputStream = FileOutputStream(destinationPath)
    val bArr: Array<Byte> = byte[1024]
    while (true) {
    val read: Int = openRawResource.read(bArr)
    if (read > 0) {
    fileOutputStream.write(bArr, 0, read)
    } else {
    openRawResource.close()
    fileOutputStream.close()
    return true
    } catch (IOException e) {
    e.printStackTrace()
    return false
}

fun copyRawFileToFile(context: Context, i: Int, destinationPath: String) {
    try {
    val openRawResource: InputStream = context.getResources().openRawResource(i)
    Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)")
    val fileOutputStream: FileOutputStream = FileOutputStream(destinationPath)
    try {
    ByteStreamsKt.copyTo$default(openRawResource, fileOutputStream, 0, 2, null)
    CloseableKt.closeFinally(fileOutputStream, null)
    return true
    } finally {
    } catch (Exception unused) {
    return false
}

fun openGooglePlayAppDetails(context: Context) {
    openGooglePlayUri(context, Uri.parse("https://play.google.com/store/apps/details?id=" + context.getPackageName()))
}

fun openGooglePlayStartScreen(context: Context) {
    openGooglePlayUri(context, Uri.parse("https://play.google.com/store"))
}

fun isAppForeground(context: Context) {
    val systemService: Any = context.getSystemService("activity")
    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager")
    val runningAppProcesses: List<RunningAppProcessInfo> = ((ActivityManager) systemService).getRunningAppProcesses()
    Intrinsics.checkNotNullExpressionValue(runningAppProcesses, "getRunningAppProcesses(...)")
    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
    if (runningAppProcessInfo.uid == context.getApplicationInfo().uid && runningAppProcessInfo.importance == 100) {
    return true
    return false
}

fun getBitmap(context: Context, i: Int) {
    return DrawableExtKt.getBitmap(AppCompatResources.getDrawable(context, i))
}

fun getDrawableFromUrl(context: Context, url: String, callback: Function1<Drawable, Unit>) {
    Glide.with(context).load(url).into((RequestBuilder<Drawable>) CustomTarget<Drawable>() {             override // com.bumptech.glide.request.target.Target
    /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition)
    void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
    callback.invoke(resource)
    override // com.bumptech.glide.request.target.Target
    void onLoadCleared(Drawable placeholder) {
    callback.invoke(null)
    override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
    void onLoadFailed(Drawable errorDrawable) {
    callback.invoke(null)
    })
}

fun isMediaVolumeMuted(context: Context) {
    val systemService: Any = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO)
    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager")
    return ((AudioManager) systemService).getStreamVolume(3) == 0
}

fun getDrawableFromUrl(context: Context, str: String, continuation: Continuation<Drawable?>) {
    val cancellableContinuationImpl: CancellableContinuationImpl = CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1)
    cancellableContinuationImpl.initCancellability()
    val cancellableContinuationImpl2: CancellableContinuationImpl = cancellableContinuationImpl
    val r2: CustomTarget<Drawable> = CustomTarget<Drawable>() {             override // com.bumptech.glide.request.target.Target
    /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition)
    void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
    if (cancellableContinuationImpl2.isActive()) {
    val cancellableContinuation: CancellableContinuation<Drawable> = cancellableContinuationImpl2
    val companion: Companion = Result.INSTANCE
    cancellableContinuation.resumeWith(Result.m1795constructorimpl(resource))
    override // com.bumptech.glide.request.target.Target
    void onLoadCleared(Drawable placeholder) {
    if (cancellableContinuationImpl2.isActive()) {
    val cancellableContinuation: CancellableContinuation<Drawable> = cancellableContinuationImpl2
    val companion: Companion = Result.INSTANCE
    cancellableContinuation.resumeWith(Result.m1795constructorimpl(null))
    override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
    void onLoadFailed(Drawable errorDrawable) {
    if (cancellableContinuationImpl2.isActive()) {
    val cancellableContinuation: CancellableContinuation<Drawable> = cancellableContinuationImpl2
    val companion: Companion = Result.INSTANCE
    cancellableContinuation.resumeWith(Result.m1795constructorimpl(null))
    }
    Glide.with(context).load(str).into((RequestBuilder<Drawable>) r2)
    cancellableContinuationImpl2.invokeOnCancellation(Function1<Throwable, Unit>() {             override // kotlin.jvm.functions.Function1
    /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
    invoke2(th)
    return Unit
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    void invoke2(Throwable th) {
    Glide.with(context).clear(r2)
    })
    val result: Any = cancellableContinuationImpl.getResult()
    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
    DebugProbesKt.probeCoroutineSuspended(continuation)
    return result
}
