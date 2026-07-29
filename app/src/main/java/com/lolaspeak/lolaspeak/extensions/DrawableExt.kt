package com.lolaspeak.lolaspeak.extensions

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.VectorDrawable
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
import androidx.core.graphics.createBitmap

val Drawable.bitmap: Bitmap?
    get() = when (this) {
        is BitmapDrawable -> bitmap
        is VectorDrawableCompat, is VectorDrawable -> {
            createBitmap(intrinsicWidth, intrinsicHeight).also {
                val c = Canvas(it)
                setBounds(0, 0, c.width, c.height)
                draw(c)
            }
        }
        else -> null
    }

