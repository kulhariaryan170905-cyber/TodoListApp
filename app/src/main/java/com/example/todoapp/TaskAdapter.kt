package com.example.todoapp

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.databinding.ItemTaskBinding

class TaskAdapter(
    private val onToggle: (Task) -> Unit,
    private val onEdit: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.Holder>(Diff) {

    class Holder(val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
        ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val task = getItem(position)
        with(holder.binding) {
            title.text = task.title
            title.paintFlags =
                if (task.isDone) title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                else title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

            // Clear the old listener first because rows are reused
            done.setOnCheckedChangeListener(null)
            done.isChecked = task.isDone
            done.setOnCheckedChangeListener { _, checked -> onToggle(task.copy(isDone = checked)) }

            title.setOnClickListener { onEdit(task) }
            delete.setOnClickListener { onDelete(task) }
        }
    }

    object Diff : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(a: Task, b: Task) = a.id == b.id
        override fun areContentsTheSame(a: Task, b: Task) = a == b
    }
}
