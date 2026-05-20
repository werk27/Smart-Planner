package com.example.smart_planner_v2.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.adapters.TaskAdapter;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rvTasks;
    private TaskAdapter adapter;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        rvTasks = findViewById(R.id.rvTodayTasks);
        rvTasks.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fabAddTask = findViewById(R.id.fabAddTask);
        fabAddTask.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddTaskActivity.class));
        });

        Button btnSubjects = findViewById(R.id.btnSubjects);
        btnSubjects.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SubjectListActivity.class));
        });

        Button btnProgress = findViewById(R.id.btnProgress);
        btnProgress.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProgressActivity.class));
        });

        loadTasks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }

    private void loadTasks() {
        List<Task> taskList = db.getAllTasks();
        adapter = new TaskAdapter(this, taskList);
        rvTasks.setAdapter(adapter);
    }
}