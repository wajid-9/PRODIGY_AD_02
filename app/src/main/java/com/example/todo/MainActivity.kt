package com.example.todo
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.EditText
import android.widget.ImageButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private val tasks = mutableListOf<String>()
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTask = findViewById<EditText>(R.id.editTask)
        val btnAdd = findViewById<ImageButton>(R.id.btnAdd)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        taskAdapter = TaskAdapter(tasks) { position ->
            val removedTask = tasks[position]
            tasks.removeAt(position)
            taskAdapter.notifyItemRemoved(position)

            // Undo option
            Snackbar.make(recyclerView, "Task deleted", Snackbar.LENGTH_LONG)
                .setAction("Undo") {
                    tasks.add(position, removedTask)
                    taskAdapter.notifyItemInserted(position)
                }.show()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = taskAdapter

        btnAdd.setOnClickListener {
            val task = editTask.text.toString().trim()
            if (task.isNotEmpty()) {
                tasks.add(task)
                taskAdapter.notifyItemInserted(tasks.size - 1)
                editTask.text.clear()
            } else {
                Snackbar.make(recyclerView, "Please enter a task", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}
