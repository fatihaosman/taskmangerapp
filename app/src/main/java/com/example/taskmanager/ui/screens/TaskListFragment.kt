package com.example.taskmanager.ui.screens

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.taskmanager.R
import com.example.taskmanager.db.TaskDatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TaskListFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper
    private lateinit var listView: ListView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_task_list, container, false)
        db = TaskDatabaseHelper(requireContext())
        listView = view.findViewById(R.id.task_list)

        loadTasks()

        val fab: FloatingActionButton = view.findViewById(R.id.fab_add)
        fab.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddTaskFragment())
                .addToBackStack(null)
                .commit()
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val tasks = db.getAllTasks()
            db.deleteTask(tasks[position].id)
            loadTasks()
            true
        }

        return view
    }

    private fun loadTasks() {
        val tasks = db.getAllTasks()
        val titles = tasks.map { it.title }
        listView.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            titles
        )
    }
}
