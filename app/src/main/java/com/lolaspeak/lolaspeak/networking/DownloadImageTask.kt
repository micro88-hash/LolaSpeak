package com.lolaspeak.lolaspeak.networking

import android.app.Activity
import android.content.Context
import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import com.lolaspeak.lolaspeak.R
import kotlin.Unit
import kotlin.jvm.functions.Function0
class DownloadImageTask {
    private var xi: ,
    private var bmImage: ImageView
    fun DownloadImageTask(bmImage: ImageView): public {
        bmImage = bmImage
    }
    fun isValidContextForGlide(context: Context): Boolean {
        if (context == null) {
        return false
        if (!(context instanceof Activity)) {
        return true
        val activity: Activity = (Activity) context
        return (activity.isDestroyed() || activity.isFinishing()) ? false : true
    }
}
