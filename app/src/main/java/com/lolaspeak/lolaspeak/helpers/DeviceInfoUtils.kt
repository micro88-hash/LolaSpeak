package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.graphics.PointF
import android.graphics.Rect
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.os.Build
import android.util.DisplayMetrics
import android.view.Display
import android.view.WindowManager
import android.view.WindowMetrics
import java.io.File
import java.util.ArrayList
import java.util.List
import kotlin.io.FilesKt
import kotlin.text.StringsKt
class DeviceInfoUtils {
    private var xi: ,
    fun DeviceInfoUtils(context: Context): public {
        context = context
    }
    fun hasHdrSupport(): Boolean {
        try {
        val systemService: Any = context.getSystemService("window")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager")
        val supportedHdrTypes: Array<Int> = ((WindowManager) systemService).getDefaultDisplay().getHdrCapabilities().getSupportedHdrTypes()
        Intrinsics.checkNotNull(supportedHdrTypes)
        return !(supportedHdrTypes.length == 0)
        } catch (Exception unused) {
        return false
    }
    fun getScreenDiagonalInInches(): Float {
        val screenSizeInInches: PointF = getScreenSizeInInches()
        try {
        val d: Double = 2
        return (float) Math.sqrt(((float) Math.pow(screenSizeInInches.x, d)) + ((float) Math.pow(screenSizeInInches.y, d)))
        } catch (Exception unused) {
        return 0.0f
    }
    fun getScreenSizeInInches(): PointF {
        int i
        int i2
        try {
        val systemService: Any = context.getSystemService("window")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager")
        val windowManager: WindowManager = (WindowManager) systemService
        val displayMetrics: DisplayMetrics = DisplayMetrics()
        if (Build.VERSION.SDK_INT >= 30) {
        val currentWindowMetrics: WindowMetrics = windowManager.getCurrentWindowMetrics()
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)")
        val bounds: Rect = currentWindowMetrics.getBounds()
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)")
        i = bounds.width()
        i2 = bounds.height()
        val display: Display = context.getDisplay()
        if (display != null) {
        display.getRealMetrics(displayMetrics)
        } else {
        windowManager.getDefaultDisplay().getMetrics(displayMetrics)
        i = displayMetrics.widthPixels
        i2 = displayMetrics.heightPixels
        return PointF(i / displayMetrics.xdpi, i2 / displayMetrics.ydpi)
        } catch (Exception unused) {
        return PointF()
    }
    fun getCpuCoresInfo(): List<Integer> {
        val arrayList: ArrayList = ArrayList()
        val i: Int = 0
        while (true) {
        val file: File = File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq")
        if (!file.exists()) {
        return arrayList
        try {
        val intOrNull: Integer = toIntOrNull(trim((CharSequence) FilesKt.readText$default(file, null, 1, null)).toString())
        if (intOrNull != null) {
        arrayList.add(intOrNull)
        } catch (Exception unused) {
        i++
    }
    fun getNetworkType(): String {
        ConnectivityManager connectivityManager
        Network activeNetwork
        NetworkCapabilities networkCapabilities
        try {
        val systemService: Any = context.getSystemService("connectivity")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager")
        connectivityManager = (ConnectivityManager) systemService
        activeNetwork = connectivityManager.getActiveNetwork()
        } catch (Exception unused) {
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
        return ""
        return networkCapabilities.hasTransport(1) ? "WIFI" : networkCapabilities.hasTransport(0) ? "MOBILE" : ""
    }
}
