package com.example.taskmanager.ui.screens

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.taskmanager.R
import com.example.taskmanager.data.Task
import com.example.taskmanager.db.TaskDatabaseHelper

class AddTaskFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_add_task, container, false)
        db = TaskDatabaseHelper(requireContext())

        val titleInput: EditText = view.findViewById(R.id.task_title)
        val descInput: EditText = view.findViewById(R.id.task_desc)
        val saveBtn: Button = view.findViewById(R.id.btn_save)

        saveBtn.setOnClickListener {
            val title = titleInput.text.toString()
            val desc = descInput.text.toString()

            if (title.isNotEmpty()) {
                db.insertTask(Task(title = title, description = desc))
                Toast.makeText(requireContext(), "Task Saved", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            } else {
                Toast.makeText(requireContext(), "Title is required", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}
