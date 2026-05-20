package com.example.smart_planner_v2.activities;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Task;

import java.util.List;

public class ProgressActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private ProgressBar progressBar;
    private TextView tvPercent, tvTotal, tvCompleted, tvPending;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        db = new DatabaseHelper(this);
        progressBar = findViewById(R.id.progressCircle);
        tvPercent = findViewById(R.id.tvProgressPercent);
        tvTotal = findViewById(R.id.tvTotalTasks);
        tvCompleted = findViewById(R.id.tvCompletedTasks);
        tvPending = findViewById(R.id.tvPendingTasks);

        calculateProgress();
    }

    private void calculateProgress() {
        List<Task> allTasks = db.getAllTasks();
        int total = allTasks.size();
        int completed = 0;

        for (Task task : allTasks) {
            if (task.isCompleted()) {
                completed++;
            }
        }

        int pending = total - completed;
        int percent = (total > 0) ? (completed * 100 / total) : 0;

        progressBar.setProgress(percent);
        tvPercent.setText(percent + "%");
        tvTotal.setText("Total Tasks: " + total);
        tvCompleted.setText("Completed: " + completed);
        tvPending.setText("Pending: " + pending);
    }
}