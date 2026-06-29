package com.lolaspeak.lolaspeak.services.remoteconfig.model

import java.util.List
import kotlin.text.StringsKt
class UpdateStatus {
    private var xi: ,
    private val minimalVersion: Int
    private val newestVersion: Int
    fun UpdateStatus(minimalVersionStr: String, newestVersionStr: String): public {
        val companion: Companion = INSTANCE
        minimalVersion = companion.getAppVersionFromString(minimalVersionStr)
        newestVersion = companion.getAppVersionFromString(newestVersionStr)
    }
    fun getMinimalVersion(): Int {
        return minimalVersion
    }
    fun getNewestVersion(): Int {
        return newestVersion
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun getAppVersionFromString(version: String): Int {
        int i
        int i2
        Integer intOrNull
        val i3: Int = 0
        List split$default = split$default((CharSequence) version, String[]{"."}, false, 0, 6, (Object) null)
        if (split$default.size() > 0) {
        val intOrNull2: Integer = toIntOrNull((String) split$default.get(0))
        i = (intOrNull2 != null ? intOrNull2.intValue() : 0) * 10000
        } else {
        i = 0
        if (split$default.size() > 1) {
        val intOrNull3: Integer = toIntOrNull((String) split$default.get(1))
        i2 = (intOrNull3 != null ? intOrNull3.intValue() : 0) * 100
        } else {
        i2 = 0
        if (split$default.size() > 2 && (intOrNull = toIntOrNull((String) split$default.get(2))) != null) {
        i3 = intOrNull.intValue()
        return i + i2 + i3
    }
}
