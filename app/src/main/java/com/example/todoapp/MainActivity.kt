package com.example.todoapp

import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val dao by lazy { AppDatabase.get(this).taskDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = TaskAdapter(
            onToggle = { lifecycleScope.launch { dao.update(it) } },
            onEdit = { showDialog(it) },
            onDelete = { lifecycleScope.launch { dao.delete(it) } }
        )
        binding.list.layoutManager = LinearLayoutManager(this)
        binding.list.adapter = adapter
        binding.add.setOnClickListener { showDialog(null) }

        // The list refreshes whenever the database changes
        lifecycleScope.launch { dao.getAll().collect { adapter.submitList(it) } }
    }

    // Used for both adding (task = null) and editing
    private fun showDialog(task: Task?) {
        val input = EditText(this).apply {
            hint = "Task name"
            setText(task?.title.orEmpty())
        }
        AlertDialog.Builder(this)
            .setTitle(if (task == null) "Add task" else "Edit task")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val text = input.text.toString().trim()
                if (text.isNotEmpty()) lifecycleScope.launch {
                    if (task == null) dao.insert(Task(title = text))
                    else dao.update(task.copy(title = text))
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
