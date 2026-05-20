package com.example.smart_planner_v2.activities;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smart_planner_v2.R;
import com.example.smart_planner_v2.database.DatabaseHelper;
import com.example.smart_planner_v2.models.Subject;
import com.example.smart_planner_v2.models.Task;
import com.example.smart_planner_v2.utils.ReminderBroadcast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AddTaskActivity extends AppCompatActivity {
    private EditText etTitle, etDescription;
    private Spinner spPriority, spSubject;
    private TextView tvDateTime;
    private DatabaseHelper db;
    private List<Subject> subjectList;
    private Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        db = new DatabaseHelper(this);
        etTitle = findViewById(R.id.etTaskTitle);
        etDescription = findViewById(R.id.etTaskDescription);
        spPriority = findViewById(R.id.spPriority);
        spSubject = findViewById(R.id.spSubject);
        tvDateTime = findViewById(R.id.tvSelectedDateTime);

        setupSpinners();

        findViewById(R.id.btnPickDate).setOnClickListener(v -> showDatePicker());
        findViewById(R.id.btnPickTime).setOnClickListener(v -> showTimePicker());

        Button btnSave = findViewById(R.id.btnSaveTask);
        btnSave.setOnClickListener(v -> saveTask());
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateDateTimeText();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showTimePicker() {
        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
            calendar.set(Calendar.MINUTE, minute);
            updateDateTimeText();
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
    }

    private void updateDateTimeText() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());
        tvDateTime.setText(sdf.format(calendar.getTime()));
    }

    private void setupSpinners() {
        // Priority Spinner
        String[] priorities = {"Low", "Medium", "High"};
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, priorities);
        spPriority.setAdapter(priorityAdapter);

        // Subject Spinner
        subjectList = db.getAllSubjects();
        List<String> subjectNames = new ArrayList<>();
        for (Subject s : subjectList) {
            subjectNames.add(s.getName());
        }
        if (subjectNames.isEmpty()) {
            subjectNames.add("No Subject");
        }
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, subjectNames);
        spSubject.setAdapter(subjectAdapter);
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();
        int priority = spPriority.getSelectedItemPosition();
        
        String subjectName = spSubject.getSelectedItem().toString();
        if (subjectName.equals("No Subject")) subjectName = "";

        if (title.isEmpty()) {
            Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
            return;
        }

        Task task = new Task(title, desc, subjectName, calendar.getTimeInMillis(), priority);
        db.addTask(task);

        scheduleNotification(title);

        Toast.makeText(this, "Task Added & Reminder Set!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void scheduleNotification(String title) {
        Intent intent = new Intent(this, ReminderBroadcast.class);
        intent.putExtra("title", title);
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, (int) System.currentTimeMillis(), intent, PendingIntent.FLAG_IMMUTABLE);
        
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
    }
}
}