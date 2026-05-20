package com.example.smart_planner_v2.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Subject;

public class AddSubjectActivity extends AppCompatActivity {
    private EditText etName;
    private Spinner spColor;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_subject);

        db = new DatabaseHelper(this);
        etName = findViewById(R.id.etSubjectName);
        spColor = findViewById(R.id.spSubjectColor);

        String[] colors = {"#F44336", "#E91E63", "#9C27B0", "#673AB7", "#3F51B5", "#2196F3", "#00BCD4", "#4CAF50", "#FFEB3B", "#FF9800"};
        String[] colorNames = {"Red", "Pink", "Purple", "Deep Purple", "Indigo", "Blue", "Cyan", "Green", "Yellow", "Orange"};
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, colorNames);
        spColor.setAdapter(adapter);

        Button btnSave = findViewById(R.id.btnSaveSubject);
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String color = colors[spColor.getSelectedItemPosition()];

            if (name.isEmpty()) {
                Toast.makeText(this, "Name is required", Toast.LENGTH_SHORT).show();
                return;
            }

            Subject subject = new Subject(name, color);
            db.addSubject(subject);

            Toast.makeText(this, "Subject Added!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}