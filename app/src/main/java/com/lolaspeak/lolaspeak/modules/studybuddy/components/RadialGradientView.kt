package com.lolaspeak.lolaspeak.modules.studybuddy.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import androidx.media3.exoplayer.upstream.CmcdData
import io.sentry.Session
class RadialGradientView : View {
    private var xi: ,
    private var shader: RadialGradient
    fun RadialGradientView(context: Context): public {
        this(context, null, 2, 0 == true ? 1 : 0)
    }
    fun RadialGradientView(context: Context, attributeSet: AttributeSet): public {
        super(context, attributeSet)
        paint = Paint(1)
    }
    fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int): Unit {
        super.onSizeChanged(w, h, oldw, oldh)
        val radialGradient: RadialGradient = RadialGradient(w / 2.0f, h, Math.max(w, h) * 1.25f, int[]{Color.parseColor("#FF31BDBB"), Color.parseColor("#FF195975"), Color.parseColor("#FF112738"), Color.parseColor("#FF000000")}, float[]{0.0f, 0.49f, 0.78f, 1.0f}, Shader.TileMode.CLAMP)
        shader = radialGradient
        paint.setShader(radialGradient)
    }
    fun onDraw(canvas: Canvas): Unit {
        super.onDraw(canvas)
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint)
    }
}
