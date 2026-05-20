package com.example.smartplanner.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartplanner.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnTasks = findViewById(R.id.btnTasks);
        Button btnSubjects = findViewById(R.id.btnSubjects);
        Button btnStudySessions = findViewById(R.id.btnStudySessions);
        Button btnStatistics = findViewById(R.id.btnStatistics);

        btnTasks.setOnClickListener(v -> {
            startActivity(new Intent(this, TaskListActivity.class));
        });

        btnSubjects.setOnClickListener(v -> {
            startActivity(new Intent(this, SubjectListActivity.class));
        });

        btnStudySessions.setOnClickListener(v -> {
            startActivity(new Intent(this, StudySessionActivity.class));
        });

        btnStatistics.setOnClickListener(v -> {
            // TODO: Implement statistics activity
        });
    }
}