package com.example.smartplanner.activities;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartplanner.R;
import com.example.smartplanner.models.StudySession;
import com.example.smartplanner.models.Subject;
import com.example.smartplanner.utils.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StudySessionActivity extends AppCompatActivity {
    private Spinner spSubject;
    private TextView tvTimer;
    private Button btnStartStop, btnSave;
    private EditText etNotes;
    private ListView lvRecentSessions;

    private DatabaseHelper db;
    private List<Subject> subjects;
    private List<StudySession> sessions;
    
    private boolean isRunning = false;
    private long startTime, endTime;
    private Handler handler = new Handler();
    private Runnable timerRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study_session);

        db = DatabaseHelper.getInstance(this);
        
        spSubject = findViewById(R.id.spSessionSubject);
        tvTimer = findViewById(R.id.tvTimer);
        btnStartStop = findViewById(R.id.btnStartStop);
        btnSave = findViewById(R.id.btnSaveSession);
        etNotes = findViewById(R.id.etSessionNotes);
        lvRecentSessions = findViewById(R.id.lvRecentSessions);

        loadSubjects();
        loadRecentSessions();

        btnStartStop.setOnClickListener(v -> {
            if (isRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });

        btnSave.setOnClickListener(v -> saveSession());

        timerRunnable = new Runnable() {
            @Override
            public void run() {
                long millis = System.currentTimeMillis() - startTime;
                int seconds = (int) (millis / 1000);
                int minutes = seconds / 60;
                int hours = minutes / 60;
                seconds = seconds % 60;
                minutes = minutes % 60;

                tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds));
                handler.postDelayed(this, 500);
            }
        };
    }

    private void loadSubjects() {
        subjects = db.getAllSubjects();
        List<String> subjectNames = new ArrayList<>();
        for (Subject s : subjects) {
            subjectNames.add(s.getName());
        }
        if (subjectNames.isEmpty()) {
            subjectNames.add("Default Subject");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, subjectNames);
        spSubject.setAdapter(adapter);
    }

    private void loadRecentSessions() {
        sessions = db.getAllStudySessions();
        List<String> sessionStrings = new ArrayList<>();
        for (int i = sessions.size() - 1; i >= 0; i--) {
            StudySession s = sessions.get(i);
            sessionStrings.add(s.getSubjectName() + ": " + s.getDurationMinutes() + " mins");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, sessionStrings);
        lvRecentSessions.setAdapter(adapter);
    }

    private void startTimer() {
        startTime = System.currentTimeMillis();
        handler.postDelayed(timerRunnable, 0);
        btnStartStop.setText("Stop");
        btnSave.setEnabled(false);
        isRunning = true;
    }

    private void stopTimer() {
        endTime = System.currentTimeMillis();
        handler.removeCallbacks(timerRunnable);
        btnStartStop.setText("Start");
        btnSave.setEnabled(true);
        isRunning = false;
    }

    private void saveSession() {
        String subjectName = spSubject.getSelectedItem().toString();
        String subjectId = "";
        for (Subject s : subjects) {
            if (s.getName().equals(subjectName)) {
                subjectId = s.getId();
                break;
            }
        }

        StudySession session = new StudySession(subjectId, subjectName, startTime, endTime);
        session.setNotes(etNotes.getText().toString());
        session.setCompleted(true);
        
        db.saveStudySession(session);
        
        Toast.makeText(this, "Session saved!", Toast.LENGTH_SHORT).show();
        btnSave.setEnabled(false);
        tvTimer.setText("00:00:00");
        etNotes.setText("");
        loadRecentSessions();
    }
}