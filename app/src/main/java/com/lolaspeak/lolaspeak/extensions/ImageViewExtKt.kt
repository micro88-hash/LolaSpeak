package com.lolaspeak.lolaspeak.extensions

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.widget.ImageView
fun grayScale(imageView: ImageView, z: Boolean) {
    ColorMatrixColorFilter colorMatrixColorFilter
    if (z) {
    val colorMatrix: ColorMatrix = ColorMatrix()
    colorMatrix.setSaturation(0.0f)
    colorMatrixColorFilter = ColorMatrixColorFilter(colorMatrix)
    } else {
    colorMatrixColorFilter = null
    imageView.setColorFilter(colorMatrixColorFilter)
}
