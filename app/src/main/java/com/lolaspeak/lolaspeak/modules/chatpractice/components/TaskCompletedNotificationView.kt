package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationItemBinding
import com.lolaspeak.lolaspeak.databinding.TaskCompletedNotificationViewBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TaskCompletedNotificationView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: TaskCompletedNotificationViewBinding =
        TaskCompletedNotificationViewBinding.inflate(LayoutInflater.from(context), this)

    private val currentList = mutableListOf<FreeSpeakingTask>()
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val adapter = TaskCompletedNotificationAdapter { task ->
        removeNotification(task)
    }

    init {
        binding.recyclerView.itemAnimator = null
        binding.recyclerView.layoutManager = LinearLayoutManager(context).apply {
            reverseLayout = true
            stackFromEnd = true
        }
        binding.recyclerView.adapter = adapter
    }

    @JvmOverloads
    fun addNotifications(tasks: List<FreeSpeakingTask>, delayMillis: Long = 300L) {
        scope.launch {
            for (task in tasks) {
                addNotification(task)
                delay(delayMillis)
            }
        }
    }

    fun addNotification(task: FreeSpeakingTask) {
        currentList.add(0, task)
        adapter.submitList(currentList.map { it.copy() })
    }

    private fun removeNotification(task: FreeSpeakingTask) {
        if (!currentList.contains(task)) return
        currentList.remove(task)
        adapter.submitList(currentList.map { it.copy() })
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        scope.cancel()
    }

    private class TaskCompletedNotificationAdapter(
        private val onRemove: (FreeSpeakingTask) -> Unit,
    ) : ListAdapter<FreeSpeakingTask, TaskCompletedNotificationAdapter.ViewHolder>(DiffCallback()) {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val itemBinding = TaskCompletedNotificationItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false,
            )
            return ViewHolder(itemBinding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(getItem(position))
        }

        override fun onViewRecycled(holder: ViewHolder) {
            super.onViewRecycled(holder)
            holder.cancelTimer()
        }

        inner class ViewHolder(
            private val binding: TaskCompletedNotificationItemBinding,
        ) : RecyclerView.ViewHolder(binding.root) {

            private var timer: Handler? = null

            fun bind(task: FreeSpeakingTask) {
                binding.taskText.text = task.translation
                itemView.alpha = 0f
                itemView.animate().cancel()
                itemView.animate().alpha(1f).setDuration(300L).withLayer().start()
                itemView.setOnClickListener {
                    itemView.performHapticFeedback()
                    timer?.removeCallbacksAndMessages(null)
                    animateAndRemove(task)
                }
                timer?.removeCallbacksAndMessages(null)
                timer = Handler(Looper.getMainLooper()).also { handler ->
                    handler.postDelayed({ animateAndRemove(task) }, 5000L)
                }
            }

            private fun animateAndRemove(task: FreeSpeakingTask) {
                itemView.animate().cancel()
                itemView.animate()
                    .alpha(0f)
                    .setDuration(300L)
                    .withEndAction { onRemove(task) }
                    .withLayer()
                    .start()
            }

            fun cancelTimer() {
                timer?.removeCallbacksAndMessages(null)
            }
        }

        private class DiffCallback : DiffUtil.ItemCallback<FreeSpeakingTask>() {
            override fun areItemsTheSame(oldItem: FreeSpeakingTask, newItem: FreeSpeakingTask): Boolean {
                return oldItem.text == newItem.text
            }

            override fun areContentsTheSame(oldItem: FreeSpeakingTask, newItem: FreeSpeakingTask): Boolean {
                return oldItem == newItem
            }
        }
    }
}
