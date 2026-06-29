package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewPropertyAnimator
import android.widget.FrameLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationItemBinding
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationViewBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import io.sentry.Session
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt
class TaskCompletedNotificationView : FrameLayout {
    private var xi: ,
    private val binding: TaskCompletedNotificationViewBinding
    private val currentList: List<FreeSpeakingTask>
    private val scope: CoroutineScope
    fun TaskCompletedNotificationView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun TaskCompletedNotificationView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun TaskCompletedNotificationView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: TaskCompletedNotificationViewBinding = TaskCompletedNotificationViewBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        currentList = ArrayList()
        scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)))
        inflate.recyclerView.setItemAnimator(null)
        val recyclerView: RecyclerView = inflate.recyclerView
        val linearLayoutManager: LinearLayoutManager = LinearLayoutManager(context)
        linearLayoutManager.setReverseLayout(true)
        linearLayoutManager.setStackFromEnd(true)
        recyclerView.setLayoutManager(linearLayoutManager)
        val taskCompletedNotificationAdapter: TaskCompletedNotificationAdapter = TaskCompletedNotificationAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit _init_$lambda$1
        _init_$lambda$1 = TaskCompletedNotificationView._init_$lambda$1(TaskCompletedNotificationView.this, (FreeSpeakingTask) obj)
        return _init_$lambda$1
        })
        adapter = taskCompletedNotificationAdapter
        inflate.recyclerView.setAdapter(taskCompletedNotificationAdapter)
    }
    fun TaskCompletedNotificationAdapter(onRemove: Function1<FreeSpeakingTask, Unit>): public {
        super(DiffCallback())
        onRemove = onRemove
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: TaskCompletedNotificationItemBinding = TaskCompletedNotificationItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingTask = getItem(position)
        Intrinsics.checkNotNull(item)
        holder.bind(item)
    }
    fun ViewHolder(taskCompletedNotificationAdapter: TaskCompletedNotificationAdapter, binding: TaskCompletedNotificationItemBinding): public {
        super(binding.getRoot())
        this$0 = taskCompletedNotificationAdapter
        binding = binding
    }
    fun bind(task: FreeSpeakingTask): Unit {
        binding.taskText.setText(task.getTranslation())
        itemView.setAlpha(0.0f)
        itemView.animate().cancel()
        itemView.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        itemView.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.bind$lambda$0(TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.this, task, view)
        })
        val handler: Handler = timer
        if (handler != null) {
        handler.removeCallbacksAndMessages(null)
        val handler2: Handler = Handler(Looper.getMainLooper())
        timer = handler2
        handler2.postDelayed(Runnable() {                     override // java.lang.Runnable
        void run() {
        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.animateAndRemove(task)
        }, 5000L)
    }
    fun animateAndRemove(task: FreeSpeakingTask): Unit {
        itemView.animate().cancel()
        val duration: ViewPropertyAnimator = itemView.animate().alpha(0.0f).setDuration(300L)
        val taskCompletedNotificationAdapter: TaskCompletedNotificationAdapter = this$0
        duration.withEndAction(Runnable() {                     override // java.lang.Runnable
        void run() {
        TaskCompletedNotificationView.TaskCompletedNotificationAdapter.ViewHolder.animateAndRemove$lambda$0(TaskCompletedNotificationView.TaskCompletedNotificationAdapter.this, task)
        }).withLayer().start()
    }
    fun cancelTimer(): Unit {
        val handler: Handler = timer
        if (handler != null) {
        handler.removeCallbacksAndMessages(null)
    }
    fun onViewRecycled(holder: ViewHolder): Unit {
        super.onViewRecycled((TaskCompletedNotificationAdapter) holder)
        holder.cancelTimer()
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FreeSpeakingTask, newItem: FreeSpeakingTask): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
