package com.example.smart_planner_v2.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.adapters.SubjectAdapter;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Subject;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class SubjectListActivity extends AppCompatActivity {
    private RecyclerView rvSubjects;
    private SubjectAdapter adapter;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_list);

        db = new DatabaseHelper(this);
        rvSubjects = findViewById(R.id.rvSubjects);
        rvSubjects.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fabAddSubject);
        fab.setOnClickListener(v -> {
            startActivity(new Intent(SubjectListActivity.this, AddSubjectActivity.class));
        });

        loadSubjects();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSubjects();
    }

    private void loadSubjects() {
        List<Subject> subjectList = db.getAllSubjects();
        adapter = new SubjectAdapter(this, subjectList);
        rvSubjects.setAdapter(adapter);
    }
}