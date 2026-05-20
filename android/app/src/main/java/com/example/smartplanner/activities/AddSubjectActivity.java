package com.example.smartplanner.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartplanner.R;
import com.example.smartplanner.models.Subject;
import com.example.smartplanner.utils.DatabaseHelper;

public class AddSubjectActivity extends AppCompatActivity {
    private EditText etSubjectName, etSubjectColor;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_subject);

        db = DatabaseHelper.getInstance(this);

        etSubjectName = findViewById(R.id.etSubjectName);
        etSubjectColor = findViewById(R.id.etSubjectColor);

        Button btnSave = findViewById(R.id.btnSaveSubject);
        btnSave.setOnClickListener(v -> saveSubject());

        Button btnCancel = findViewById(R.id.btnCancelSubject);
        btnCancel.setOnClickListener(v -> finish());
    }

    private void saveSubject() {
        String name = etSubjectName.getText().toString().trim();
        String color = etSubjectColor.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter a subject name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (color.isEmpty()) {
            color = "#2196F3"; // Default blue color
        }

        Subject subject = new Subject(name, color);
        db.saveSubject(subject);

        Toast.makeText(this, "Subject saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}