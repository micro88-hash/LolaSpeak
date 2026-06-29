package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.exifinterface.media.ExifInterface
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
class ViewBindingAdapter {
    private var xi: ,
    private var bindingInflater: T>
    private var onViewCreated: Unit>
    fun getItemCount(): Int {
        return 1
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
    }
    fun ViewBindingAdapter(bindingInflater: Function3<LayoutInflater, ViewGroup, Boolean, T>, onViewCreated: Function1<T, Unit>): public {
        bindingInflater = bindingInflater
        onViewCreated = onViewCreated
    }
    fun getBinding(): T {
        return binding
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater: LayoutInflater = LayoutInflater.from(parent.getContext())
        Intrinsics.checkNotNullExpressionValue(inflater, "from(...)")
        return ViewBindingViewHolder(bindingInflater.invoke(inflater, parent, false))
    }
    fun ViewBindingViewHolder(binding: T): public {
        super(binding.getRoot())
        ViewBindingAdapter.binding = binding
        ViewBindingAdapter.onViewCreated.invoke(binding)
    }
}
