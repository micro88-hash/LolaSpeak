package com.lolaspeak.lolaspeak.helpers

import android.R
import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.StateListDrawable
import androidx.appcompat.content.res.AppCompatResources
import androidx.media3.extractor.ts.PsExtractor
import com.lolaspeak.lolaspeak.components.RoundedCompositeDrawable
import io.sentry.ProfilingTraceData
object BackgroundFactory {
    private var k: ,
    private var drawable2: Drawable
    private var drawable3: Drawable
    private var drawable4: Drawable
    fun createRoundedCompositeDrawable(context: Context, topStartDp: Float, topEndDp: Float, bottomEndDp: Float, bottomStartDp: Float, strokeWidthDp: Float, borderResId: Integer, fillResId: Integer): Drawable {
        Drawable drawable
        Drawable drawable2
        val drawable3: Drawable = null
        if (borderResId != null) {
        val drawable4: Drawable = AppCompatResources.getDrawable(context, borderResId.intValue())
        drawable = drawable4 != null ? drawable4.mutate() : null
        } else {
        drawable = null
        if (fillResId != null && (drawable2 = AppCompatResources.getDrawable(context, fillResId.intValue())) != null) {
        drawable3 = drawable2.mutate()
        return RoundedCompositeDrawable(context, topStartDp, topEndDp, bottomEndDp, bottomStartDp, strokeWidthDp, drawable, drawable3)
    }
    fun addIfNotNull(stateListDrawable: StateListDrawable, iArr: Array<Int>, drawable: Drawable): Unit {
        if (drawable != null) {
        stateListDrawable.addState(iArr, drawable)
    }
    fun buildStateListDrawable(normal: Drawable, pressed: Drawable, focused: Drawable, selected: Drawable, disabled: Drawable): StateListDrawable {
        val stateListDrawable: StateListDrawable = StateListDrawable()
        val backgroundFactory: BackgroundFactory = INSTANCE
        backgroundFactory.addIfNotNull(stateListDrawable, int[]{-16842910}, disabled)
        backgroundFactory.addIfNotNull(stateListDrawable, int[]{R.attr.state_selected}, selected)
        backgroundFactory.addIfNotNull(stateListDrawable, int[]{R.attr.state_pressed}, pressed)
        backgroundFactory.addIfNotNull(stateListDrawable, int[]{R.attr.state_focused}, focused)
        stateListDrawable.addState(int[0], normal)
        return stateListDrawable
    }
    fun primaryButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill))
        createRoundedCompositeDrawable2.setAlpha(204)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill)))
    }
    fun primaryButtonLoading(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_fill))
        createRoundedCompositeDrawable.setAlpha(204)
        return createRoundedCompositeDrawable
    }
    fun secondaryButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill))
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill)))
    }
    fun highlightedButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill))
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null)
    }
    fun gradientButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill))
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null)
    }
    fun greenButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_fill))
        createRoundedCompositeDrawable2.setAlpha(PsExtractor.AUDIO_STREAM)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null)
    }
    fun textInput(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return buildStateListDrawable(createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), null, createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_error), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill)), null)
    }
    fun segmentedProgressNormal(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_normal))
    }
    fun segmentedProgressCurrent(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_current), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_current))
    }
    fun listItemNormal(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill))
    }
    fun listItemGradientBorder(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.gradient_border_yellow_blue_pink), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill))
    }
    fun listItemSelected(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill))
    }
    fun listItemCorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_correct_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_correct_fill))
    }
    fun listItemIncorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_fill))
    }
    fun normalTextInput(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill))
    }
    fun focusedTextInput(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.text_input_fill))
    }
    fun cardViewNormal(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.estimated_result_item_bg))
    }
    fun cardViewGreen(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.secondary_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.list_item_green_fill))
    }
    fun paywallBadge(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.paywall_badge_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.paywall_badge_fill))
    }
    fun grammarSpeakingCurrentTaskCorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_correct_border), null)
    }
    fun grammarSpeakingCurrentTaskIncorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_incorrect_border), null)
    }
    fun grammarSpeakingChatTask(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_task_fill))
    }
    fun grammarSpeakingChatCorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_correct_fill))
    }
    fun grammarSpeakingChatIncorrect(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_incorrect_fill))
    }
    fun chatBottomPanel(context: Context): Drawable {
        return createRoundedCompositeDrawable(context, 32.0f, 32.0f, 0.0f, 0.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_fill))
    }
    fun chatPartnerMessage(context: Context): Drawable {
        return createRoundedCompositeDrawable(context, 16.0f, 16.0f, 16.0f, 0.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_fill))
    }
    fun chatUserMessage(context: Context): Drawable {
        return createRoundedCompositeDrawable(context, 16.0f, 16.0f, 0.0f, 16.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_user_message_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_user_message_fill))
    }
    fun chatInfoItem(context: Context): Drawable {
        return createRoundedCompositeDrawable(context, 16.0f, 1.0f, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.bg_white), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_info_item_background))
    }
    fun chatHintButton(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        val createRoundedCompositeDrawable: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill))
        val createRoundedCompositeDrawable2: Drawable = createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.green_button_border), Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill))
        createRoundedCompositeDrawable2.setAlpha(242)
        return buildStateListDrawable(createRoundedCompositeDrawable, createRoundedCompositeDrawable2, null, null, null)
    }
    fun chatFreeSpeakingErrorAnswer(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.free_speaking_error_answer_border), null)
    }
    fun chatTaskContainerNormal(context: Context, radiusDp: Float, strokeWidthDp: Float): Drawable {
        return createRoundedCompositeDrawable(context, radiusDp, strokeWidthDp, Integer.valueOf(com.lolaspeak.lolaspeak.R.drawable.chats_task_container_normal_border), null)
    }
}
