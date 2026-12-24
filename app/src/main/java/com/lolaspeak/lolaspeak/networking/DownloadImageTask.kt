package com.lolaspeak.lolaspeak.networking

import android.app.Activity
import android.content.Context
import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import com.lolaspeak.lolaspeak.R

class DownloadImageTask(private var bmImage: ImageView) {

    fun execute(imageUrl: String?, animate: Boolean = true, complete: (() -> Unit)? = null) {
        execute(bmImage.context, imageUrl, animate, complete)
    }

    private fun execute(context: Context, imageUrl: String?, animate: Boolean, complete: (() -> Unit)?) {
        if (imageUrl.isNullOrEmpty()) {
            bmImage.setImageResource(R.color.transparent)
            complete?.invoke()
            return
        }
        if (!isValidContextForGlide(context)) return
        if (isOnline(imageUrl)) {   // offline mode never loads from the network: this image has no local file
            bmImage.setImageResource(R.color.transparent)
            complete?.invoke()
            return
        }

        val request = Glide.with(context).load(imageUrl)
        if (animate) {
            request.transition(DrawableTransitionOptions.withCrossFade())
        }
        request.listener(
            object : RequestListener<Drawable> {
                override fun onLoadFailed(
                    e: GlideException?,
                    model: Any?,
                    target: Target<Drawable>,
                    isFirstResource: Boolean,
                ): Boolean {
                    complete?.invoke()
                    return false
                }

                override fun onResourceReady(
                    resource: Drawable,
                    model: Any,
                    target: Target<Drawable>?,
                    dataSource: DataSource,
                    isFirstResource: Boolean,
                ): Boolean {
                    complete?.invoke()
                    return false
                }
            },
        ).into(bmImage)
    }

    companion object {
        fun preload(context: Context, imageUrl: String?) {
            if (isValidContextForGlide(context) && !imageUrl.isNullOrEmpty() && !isOnline(imageUrl)) {
                Glide.with(context).load(imageUrl).preload()
            }
        }

        /** An http(s) URL while the app is offline: the image is not loaded (local images are file:/// paths). */
        private fun isOnline(url: String): Boolean =
            OfflineMode.enabled && (url.startsWith("http://") || url.startsWith("https://"))

        private fun isValidContextForGlide(context: Context?): Boolean {
            if (context == null) {
                return false
            }
            if (context is Activity) {
                return !context.isDestroyed && !context.isFinishing
            }
            return true
        }
    }
}
