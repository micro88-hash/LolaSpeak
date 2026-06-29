package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.text.StringsKt
data class PuzzleItemViewHolder(
    val binding: WordsPuzzlePracticeItemBinding,
    val parentAdapter: WordsPracticeItemsAdapter,
    val selectedIds: List<Integer>,
    val sourceAdapter: PuzzleSourceWordItemAdapter,
    val targetAdapter: PuzzleTargetWordItemAdapter,
    val touchHelper: ItemTouchHelper,
    val errorIndices: List<Integer>,
    val isCorrect: Boolean
)
