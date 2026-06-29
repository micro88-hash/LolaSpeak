package com.lolaspeak.lolaspeak.extensions

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.VectorDrawable
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
fun getBitmap(drawable: Drawable) {
    if (drawable instanceof BitmapDrawable) {
    return ((BitmapDrawable) drawable).getBitmap()
    if (!(drawable instanceof VectorDrawableCompat) && !(drawable instanceof VectorDrawable)) {
    return null
    val createBitmap: Bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888)
    Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)")
    val canvas: Canvas = Canvas(createBitmap)
    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight())
    drawable.draw(canvas)
    return createBitmap
}
