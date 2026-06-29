package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleSourceWordItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
data class PuzzleSourceWordItemAdapter(
    val onItemClicked: Function1<Integer, Unit>,
    val onTextToSpeech: Function1<String, Unit>,
    val binding: WordsPuzzleSourceWordItemBinding,
    val normalBackground: Drawable,
    val selectedBackground: Drawable,
    val isSelected: Boolean
)
