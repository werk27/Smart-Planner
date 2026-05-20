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
import com.example.smartplanner.adapters.SubjectAdapter;
import com.example.smartplanner.models.Subject;
import com.example.smartplanner.utils.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class SubjectListActivity extends AppCompatActivity {
    private ListView lvSubjects;
    private TextView tvEmpty;
    private DatabaseHelper db;
    private List<Subject> subjectList;
    private SubjectAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_list);

        lvSubjects = findViewById(R.id.lvSubjects);
        tvEmpty = findViewById(R.id.tvEmptySubjects);

        db = DatabaseHelper.getInstance(this);
        subjectList = new ArrayList<>();

        adapter = new SubjectAdapter(this, subjectList);
        lvSubjects.setAdapter(adapter);

        lvSubjects.setOnItemLongClickListener((parent, view, position, id) -> {
            Subject subject = subjectList.get(position);
            db.deleteSubject(subject.getId());
            loadSubjects();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSubjects();
    }

    private void loadSubjects() {
        subjectList.clear();
        subjectList.addAll(db.getAllSubjects());
        adapter.notifyDataSetChanged();

        if (subjectList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            lvSubjects.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            lvSubjects.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_subject_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            startActivity(new Intent(this, AddSubjectActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}