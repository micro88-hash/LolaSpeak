package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import io.sentry.SentryEvent
import java.io.IOException
import kotlin.Unit
import kotlin.jvm.functions.Function1
import org.vosk.Model
import org.vosk.android.StorageService
object VoskModelHelper {
    private var xi: ,
    fun VoskModelHelper(): private {

    }
    fun getRecognitionModel(): Model {
        return recognitionModel
    }
    fun initModel(context: Context, onError: Function1<IOException, Unit>): Unit {
        if (recognitionModel == null) {
        StorageService.unpack(context, "model-en-us", "model", StorageService.Callback() {                 override // org.vosk.android.StorageService.Callback
        void onComplete(Object obj) {
        VoskModelHelper.recognitionModel = (Model) obj
        }, StorageService.Callback() {                 override // org.vosk.android.StorageService.Callback
        void onComplete(Object obj) {
        VoskModelHelper.initModel$lambda$1(Function1.this, (IOException) obj)
        })
    }
}
