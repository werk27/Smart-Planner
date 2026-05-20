package com.example.smartplanner.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartplanner.R;
import com.example.smartplanner.models.Task;
import com.example.smartplanner.utils.DatabaseHelper;

import java.util.List;
import java.util.ArrayList;

public class AddTaskActivity extends AppCompatActivity {
    private EditText etTitle, etDescription, etDueDate;
    private Spinner spPriority, spSubject;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        db = DatabaseHelper.getInstance(this);

        etTitle = findViewById(R.id.etTaskTitle);
        etDescription = findViewById(R.id.etTaskDescription);
        etDueDate = findViewById(R.id.etDueDate);
        spPriority = findViewById(R.id.spPriority);
        spSubject = findViewById(R.id.spSubject);

        // Setup priority spinner
        String[] priorities = {"Low", "Medium", "High"};
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, priorities);
        spPriority.setAdapter(priorityAdapter);

        // Setup subject spinner
        loadSubjects();

        Button btnSave = findViewById(R.id.btnSaveTask);
        btnSave.setOnClickListener(v -> saveTask());

        Button btnCancel = findViewById(R.id.btnCancel);
        btnCancel.setOnClickListener(v -> finish());
    }

    private void loadSubjects() {
        List<String> subjectNames = new ArrayList<>();
        subjectNames.add("No Subject");
        for (com.example.smartplanner.models.Subject subject : db.getAllSubjects()) {
            subjectNames.add(subject.getName());
        }
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, subjectNames);
        spSubject.setAdapter(subjectAdapter);
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String subject = spSubject.getSelectedItem().toString();
        if (subject.equals("No Subject")) subject = "";

        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a task title", Toast.LENGTH_SHORT).show();
            return;
        }

        long dueDate = System.currentTimeMillis() + 86400000; // Default: tomorrow
        try {
            // Parse date if provided (simplified - in production use proper date picker)
            if (!etDueDate.getText().toString().isEmpty()) {
                // Add date parsing logic here
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        int priority = spPriority.getSelectedItemPosition() + 1;

        Task task = new Task(title, description, subject, dueDate, priority);
        db.saveTask(task);

        Toast.makeText(this, "Task saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}