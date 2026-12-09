package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.os.Bundle
import android.os.Parcelable
import android.text.TextPaint
import android.text.TextUtils
import android.util.AttributeSet
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import kotlin.math.cos
open class ArcProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private val rectF = RectF()
    var progress: Float = 0f
        set(value) {
            field = value
            invalidate()
        }
    private var suffixText = "%"
    private val defaultFinishedColor = Color.WHITE
    private val defaultUnfinishedColor = Color.rgb(72, 106, 176)
    private val defaultTextColor = Color.rgb(66, 145, 241)
    private val defaultMax = 100
    private val defaultArcAngle = 288f
    private var defaultTextSize = UIHelper.dip2px(context, 18f).toFloat()
    private val minSize = UIHelper.dip2px(context, 100f)
    private val defaultSuffixTextSize = UIHelper.dip2px(context, 15f).toFloat()
    private val defaultSuffixPadding = UIHelper.dip2px(context, 4f).toFloat()
    private val defaultSuffixText = "%"
    private val defaultBottomTextSize = UIHelper.dip2px(context, 10f).toFloat()
    private val defaultStrokeWidth = UIHelper.dip2px(context, 4f).toFloat()

    private var finishedStrokeColor = defaultFinishedColor
    private var finishedGradientStartColor = -1
    private var finishedGradientCenterColor = -1
    private var finishedGradientEndColor = -1
    private var unfinishedStrokeColor = defaultUnfinishedColor
    private var textColor = defaultTextColor
    private var textSize = defaultTextSize
    private var arcAngle = defaultArcAngle
    private var max = defaultMax
    private var strokeWidth = defaultStrokeWidth
    private var suffixTextSize = defaultSuffixTextSize
    private var suffixTextPadding = defaultSuffixPadding
    private var bottomTextSize = defaultBottomTextSize
    private var bottomText: String? = null
    private var text: String? = null
    private var typeFace: Typeface? = null
    private var gradient: LinearGradient? = null
    private var arcBottomHeight = 0f

    protected lateinit var textPaint: TextPaint
    protected lateinit var paint: Paint

    init {
        defaultTextSize = UIHelper.dip2px(context, 40f).toFloat()
        textSize = defaultTextSize
        val typedArray = context.theme.obtainStyledAttributes(attrs, R.styleable.ArcProgress, defStyleAttr, 0)
        try {
            initByAttributes(typedArray)
        } finally {
            typedArray.recycle()
        }
        initPainters()
    }

    protected open fun initByAttributes(typedArray: TypedArray) {
        finishedStrokeColor = typedArray.getColor(R.styleable.ArcProgress_arc_finished_color, defaultFinishedColor)
        finishedGradientStartColor =
            typedArray.getColor(R.styleable.ArcProgress_arc_finished_gradient_start, -1)
        finishedGradientCenterColor =
            typedArray.getColor(R.styleable.ArcProgress_arc_finished_gradient_center, -1)
        finishedGradientEndColor =
            typedArray.getColor(R.styleable.ArcProgress_arc_finished_gradient_end, -1)
        unfinishedStrokeColor =
            typedArray.getColor(R.styleable.ArcProgress_arc_unfinished_color, defaultUnfinishedColor)
        textColor = typedArray.getColor(R.styleable.ArcProgress_arc_text_color, defaultTextColor)
        textSize = typedArray.getDimension(R.styleable.ArcProgress_arc_text_size, defaultTextSize)
        arcAngle = typedArray.getFloat(R.styleable.ArcProgress_arc_angle, defaultArcAngle)
        max = typedArray.getInt(R.styleable.ArcProgress_arc_max, defaultMax)
        progress = typedArray.getFloat(R.styleable.ArcProgress_arc_progress, 0f)
        strokeWidth = typedArray.getDimension(R.styleable.ArcProgress_arc_stroke_width, defaultStrokeWidth)
        suffixTextSize =
            typedArray.getDimension(R.styleable.ArcProgress_arc_suffix_text_size, defaultSuffixTextSize)
        suffixText = typedArray.getString(R.styleable.ArcProgress_arc_suffix_text)
            ?.takeUnless { TextUtils.isEmpty(it) }
            ?: defaultSuffixText
        suffixTextPadding =
            typedArray.getDimension(R.styleable.ArcProgress_arc_suffix_text_padding, defaultSuffixPadding)
        bottomTextSize =
            typedArray.getDimension(R.styleable.ArcProgress_arc_bottom_text_size, defaultBottomTextSize)
        bottomText = typedArray.getString(R.styleable.ArcProgress_arc_bottom_text)
        typeFace = typedArray.getFont(R.styleable.ArcProgress_arc_suffix_text_font)
    }

    protected open fun initPainters() {
        textPaint = TextPaint().apply {
            color = textColor
            textSize = this@ArcProgress.textSize
            isAntiAlias = true
        }
        paint = Paint().apply {
            color = defaultUnfinishedColor
            isAntiAlias = true
            strokeWidth = this@ArcProgress.strokeWidth
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
        }
    }

    override fun invalidate() {
        initPainters()
        super.invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        initGradientShader()
    }

    private fun initGradientShader() {
        val startColor = finishedGradientStartColor
        val endColor = finishedGradientEndColor
        if (width <= 0 || startColor == -1 || endColor == -1) {
            return
        }
        val centerColor = finishedGradientCenterColor
        val (positions, colors) = if (centerColor != -1) {
            floatArrayOf(0f, 0.5f, 1f) to intArrayOf(startColor, centerColor, endColor)
        } else {
            floatArrayOf(0f, 1f) to intArrayOf(startColor, endColor)
        }
        gradient = LinearGradient(
            0f,
            0f,
            width.toFloat(),
            0f,
            colors,
            positions,
            Shader.TileMode.CLAMP,
        )
    }

    fun getStrokeWidth(): Float = strokeWidth

    fun setStrokeWidth(value: Float) {
        strokeWidth = value
        invalidate()
    }

    fun getSuffixTextSize(): Float = suffixTextSize

    fun setSuffixTextSize(value: Float) {
        suffixTextSize = value
        invalidate()
    }

    fun getBottomText(): String? = bottomText

    fun setBottomText(value: String?) {
        bottomText = value
        invalidate()
    }

    fun getMax(): Int = max

    fun setMax(value: Int) {
        if (value > 0) {
            max = value
            invalidate()
        }
    }

    fun getBottomTextSize(): Float = bottomTextSize

    fun setBottomTextSize(value: Float) {
        bottomTextSize = value
        invalidate()
    }

    fun getText(): String? = text

    fun setText(value: String?) {
        text = value
        invalidate()
    }

    fun setDefaultText() {
        text = progress.toString()
        invalidate()
    }

    fun getTextSize(): Float = textSize

    fun setTextSize(value: Float) {
        textSize = value
        invalidate()
    }

    fun getTextColor(): Int = textColor

    fun setTextColor(value: Int) {
        textColor = value
        invalidate()
    }

    fun getFinishedStrokeColor(): Int = finishedStrokeColor

    fun setFinishedStrokeColor(value: Int) {
        finishedStrokeColor = value
        invalidate()
    }

    fun getFinishedGradientStartColor(): Int = finishedGradientStartColor

    fun setFinishedGradientStartColor(value: Int) {
        finishedGradientStartColor = value
        invalidate()
    }

    fun getFinishedGradientCenterColor(): Int = finishedGradientCenterColor

    fun setFinishedGradientCenterColor(value: Int) {
        finishedGradientCenterColor = value
        invalidate()
    }

    fun getFinishedGradientEndColor(): Int = finishedGradientEndColor

    fun setFinishedGradientEndColor(value: Int) {
        finishedGradientEndColor = value
        invalidate()
    }

    fun getUnfinishedStrokeColor(): Int = unfinishedStrokeColor

    fun setUnfinishedStrokeColor(value: Int) {
        unfinishedStrokeColor = value
        invalidate()
    }

    fun getArcAngle(): Float = arcAngle

    fun setArcAngle(value: Float) {
        arcAngle = value
        invalidate()
    }

    fun getSuffixText(): String = suffixText

    fun setSuffixText(value: String) {
        suffixText = value
        invalidate()
    }

    fun getSuffixTextPadding(): Float = suffixTextPadding

    fun setSuffixTextPadding(value: Float) {
        suffixTextPadding = value
        invalidate()
    }

    override fun getSuggestedMinimumHeight(): Int = minSize

    override fun getSuggestedMinimumWidth(): Int = minSize

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        setMeasuredDimension(widthMeasureSpec, heightMeasureSpec)
        val size = MeasureSpec.getSize(widthMeasureSpec)
        val halfStroke = strokeWidth / 2f
        rectF.set(halfStroke, halfStroke, size - halfStroke, MeasureSpec.getSize(widthMeasureSpec) - halfStroke)
        arcBottomHeight = (size / 2f) * (1f - cos(Math.toRadians(((360f - arcAngle) / 2f).toDouble()))).toFloat()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val startAngle = 270f - arcAngle / 2f
        val sweepAngle = (progress / max) * arcAngle
        paint.shader = null
        paint.color = unfinishedStrokeColor
        canvas.drawArc(rectF, startAngle, arcAngle, false, paint)
        paint.shader = gradient
        paint.color = finishedStrokeColor
        canvas.drawArc(rectF, startAngle, sweepAngle, false, paint)
        if (arcBottomHeight == 0f) {
            arcBottomHeight = (width / 2f) * (1f - cos(Math.toRadians(((360f - arcAngle) / 2f).toDouble()))).toFloat()
        }
    }

    override fun onSaveInstanceState(): Parcelable {
        return Bundle().apply {
            putParcelable(INSTANCE_STATE, super.onSaveInstanceState())
            putFloat(INSTANCE_STROKE_WIDTH, strokeWidth)
            putFloat(INSTANCE_SUFFIX_TEXT_SIZE, suffixTextSize)
            putFloat(INSTANCE_SUFFIX_TEXT_PADDING, suffixTextPadding)
            putFloat(INSTANCE_BOTTOM_TEXT_SIZE, bottomTextSize)
            putString(INSTANCE_BOTTOM_TEXT, bottomText)
            putFloat(INSTANCE_TEXT_SIZE, textSize)
            putInt(INSTANCE_TEXT_COLOR, textColor)
            putFloat(INSTANCE_PROGRESS, progress)
            putInt(INSTANCE_MAX, max)
            putInt(INSTANCE_FINISHED_STROKE_COLOR, finishedStrokeColor)
            putInt(INSTANCE_FINISHED_GRADIENT_START_COLOR, finishedGradientStartColor)
            putInt(INSTANCE_FINISHED_GRADIENT_CENTER_COLOR, finishedGradientCenterColor)
            putInt(INSTANCE_FINISHED_GRADIENT_END_COLOR, finishedGradientEndColor)
            putInt(INSTANCE_UNFINISHED_STROKE_COLOR, unfinishedStrokeColor)
            putFloat(INSTANCE_ARC_ANGLE, arcAngle)
            putString(INSTANCE_SUFFIX, suffixText)
        }
    }

    override fun onRestoreInstanceState(state: Parcelable?) {
        if (state is Bundle) {
            strokeWidth = state.getFloat(INSTANCE_STROKE_WIDTH)
            suffixTextSize = state.getFloat(INSTANCE_SUFFIX_TEXT_SIZE)
            suffixTextPadding = state.getFloat(INSTANCE_SUFFIX_TEXT_PADDING)
            bottomTextSize = state.getFloat(INSTANCE_BOTTOM_TEXT_SIZE)
            bottomText = state.getString(INSTANCE_BOTTOM_TEXT)
            textSize = state.getFloat(INSTANCE_TEXT_SIZE)
            textColor = state.getInt(INSTANCE_TEXT_COLOR)
            setMax(state.getInt(INSTANCE_MAX))
            progress = state.getFloat(INSTANCE_PROGRESS)
            finishedStrokeColor = state.getInt(INSTANCE_FINISHED_STROKE_COLOR)
            finishedGradientStartColor = state.getInt(INSTANCE_FINISHED_GRADIENT_START_COLOR)
            finishedGradientCenterColor = state.getInt(INSTANCE_FINISHED_GRADIENT_CENTER_COLOR)
            finishedGradientEndColor = state.getInt(INSTANCE_FINISHED_GRADIENT_END_COLOR)
            unfinishedStrokeColor = state.getInt(INSTANCE_UNFINISHED_STROKE_COLOR)
            suffixText = state.getString(INSTANCE_SUFFIX) ?: suffixText
            initPainters()
            super.onRestoreInstanceState(state.getParcelable(INSTANCE_STATE))
        } else {
            super.onRestoreInstanceState(state)
        }
    }

    companion object {
        private const val INSTANCE_STATE = "saved_instance"
        private const val INSTANCE_STROKE_WIDTH = "stroke_width"
        private const val INSTANCE_SUFFIX_TEXT_SIZE = "suffix_text_size"
        private const val INSTANCE_SUFFIX_TEXT_PADDING = "suffix_text_padding"
        private const val INSTANCE_BOTTOM_TEXT_SIZE = "bottom_text_size"
        private const val INSTANCE_BOTTOM_TEXT = "bottom_text"
        private const val INSTANCE_TEXT_SIZE = "text_size"
        private const val INSTANCE_TEXT_COLOR = "text_color"
        private const val INSTANCE_PROGRESS = "progress"
        private const val INSTANCE_MAX = "max"
        private const val INSTANCE_FINISHED_STROKE_COLOR = "finished_stroke_color"
        private const val INSTANCE_FINISHED_GRADIENT_START_COLOR = "finished_gradient_start_color"
        private const val INSTANCE_FINISHED_GRADIENT_CENTER_COLOR = "finished_gradient_center_color"
        private const val INSTANCE_FINISHED_GRADIENT_END_COLOR = "finished_gradient_end_color"
        private const val INSTANCE_UNFINISHED_STROKE_COLOR = "unfinished_stroke_color"
        private const val INSTANCE_ARC_ANGLE = "arc_angle"
        private const val INSTANCE_SUFFIX = "suffix"
    }
}
