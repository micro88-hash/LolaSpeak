package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.GenericListHeaderBinding
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
enum class GenericListHeaderAdapter {
    ARROW("ARROW", 0),
    CROSS("CROSS", 1)

}
