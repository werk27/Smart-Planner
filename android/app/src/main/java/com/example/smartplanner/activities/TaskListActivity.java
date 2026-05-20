package com.example.smartplanner.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartplanner.R;
import com.example.smartplanner.adapters.TaskAdapter;
import com.example.smartplanner.models.Task;
import com.example.smartplanner.utils.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class TaskListActivity extends AppCompatActivity {
    private ListView lvTasks;
    private TextView tvEmpty;
    private DatabaseHelper db;
    private List<Task> taskList;
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        lvTasks = findViewById(R.id.lvTasks);
        tvEmpty = findViewById(R.id.tvEmptyTasks);

        db = DatabaseHelper.getInstance(this);
        taskList = new ArrayList<>();

        adapter = new TaskAdapter(this, taskList);
        lvTasks.setAdapter(adapter);

        lvTasks.setOnItemClickListener((parent, view, position, id) -> {
            Task task = taskList.get(position);
            task.setCompleted(!task.isCompleted());
            db.updateTask(task);
            loadTasks();
        });

        lvTasks.setOnItemLongClickListener((parent, view, position, id) -> {
            Task task = taskList.get(position);
            db.deleteTask(task.getId());
            loadTasks();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }

    private void loadTasks() {
        taskList.clear();
        taskList.addAll(db.getAllTasks());
        adapter.notifyDataSetChanged();

        if (taskList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            lvTasks.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            lvTasks.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_task_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            startActivity(new Intent(this, AddTaskActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}