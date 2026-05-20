package com.example.smartplanner.utils;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import com.example.smartplanner.models.Task;
import com.example.smartplanner.models.Subject;
import com.example.smartplanner.models.StudySession;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private static final String PREFS_NAME = "smart_planner_prefs";
    private static final String KEY_TASKS = "tasks";
    private static final String KEY_SUBJECTS = "subjects";
    private static final String KEY_SESSIONS = "sessions";

    private SharedPreferences prefs;
    private static DatabaseHelper instance;

    private DatabaseHelper(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context);
        }
        return instance;
    }

    // Task operations
    public void saveTask(Task task) {
        List<Task> tasks = getAllTasks();
        tasks.add(task);
        saveTasks(tasks);
    }

    public void updateTask(Task task) {
        List<Task> tasks = getAllTasks();
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(task.getId())) {
                tasks.set(i, task);
                break;
            }
        }
        saveTasks(tasks);
    }

    public void deleteTask(String taskId) {
        List<Task> tasks = getAllTasks();
        tasks.removeIf(task -> task.getId().equals(taskId));
        saveTasks(tasks);
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        String json = prefs.getString(KEY_TASKS, "[]");
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Task task = new Task();
                task.setId(obj.getString("id"));
                task.setTitle(obj.getString("title"));
                task.setDescription(obj.optString("description", ""));
                task.setSubject(obj.optString("subject", ""));
                task.setDueDate(obj.getLong("dueDate"));
                task.setPriority(obj.getInt("priority"));
                task.setCompleted(obj.getBoolean("isCompleted"));
                task.setCreatedAt(obj.getLong("createdAt"));
                tasks.add(task);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tasks;
    }

    private void saveTasks(List<Task> tasks) {
        JSONArray jsonArray = new JSONArray();
        for (Task task : tasks) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", task.getId());
                obj.put("title", task.getTitle());
                obj.put("description", task.getDescription());
                obj.put("subject", task.getSubject());
                obj.put("dueDate", task.getDueDate());
                obj.put("priority", task.getPriority());
                obj.put("isCompleted", task.isCompleted());
                obj.put("createdAt", task.getCreatedAt());
                jsonArray.put(obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_TASKS, jsonArray.toString()).apply();
    }

    // Subject operations
    public void saveSubject(Subject subject) {
        List<Subject> subjects = getAllSubjects();
        subjects.add(subject);
        saveSubjects(subjects);
    }

    public void deleteSubject(String subjectId) {
        List<Subject> subjects = getAllSubjects();
        subjects.removeIf(subject -> subject.getId().equals(subjectId));
        saveSubjects(subjects);
    }

    public List<Subject> getAllSubjects() {
        List<Subject> subjects = new ArrayList<>();
        String json = prefs.getString(KEY_SUBJECTS, "[]");
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Subject subject = new Subject();
                subject.setId(obj.getString("id"));
                subject.setName(obj.getString("name"));
                subject.setColor(obj.optString("color", "#2196F3"));
                subject.setTotalStudyHours(obj.optInt("totalStudyHours", 0));
                subject.setCreatedAt(obj.getLong("createdAt"));
                subjects.add(subject);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return subjects;
    }

    private void saveSubjects(List<Subject> subjects) {
        JSONArray jsonArray = new JSONArray();
        for (Subject subject : subjects) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", subject.getId());
                obj.put("name", subject.getName());
                obj.put("color", subject.getColor());
                obj.put("totalStudyHours", subject.getTotalStudyHours());
                obj.put("createdAt", subject.getCreatedAt());
                jsonArray.put(obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_SUBJECTS, jsonArray.toString()).apply();
    }

    // Study Session operations
    public void saveStudySession(StudySession session) {
        List<StudySession> sessions = getAllStudySessions();
        sessions.add(session);
        saveStudySessions(sessions);
    }

    public List<StudySession> getAllStudySessions() {
        List<StudySession> sessions = new ArrayList<>();
        String json = prefs.getString(KEY_SESSIONS, "[]");
        try {
            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                StudySession session = new StudySession();
                session.setId(obj.getString("id"));
                session.setSubjectId(obj.getString("subjectId"));
                session.setSubjectName(obj.getString("subjectName"));
                session.setStartTime(obj.getLong("startTime"));
                session.setEndTime(obj.getLong("endTime"));
                session.setNotes(obj.optString("notes", ""));
                session.setCompleted(obj.getBoolean("isCompleted"));
                sessions.add(session);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sessions;
    }

    private void saveStudySessions(List<StudySession> sessions) {
        JSONArray jsonArray = new JSONArray();
        for (StudySession session : sessions) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", session.getId());
                obj.put("subjectId", session.getSubjectId());
                obj.put("subjectName", session.getSubjectName());
                obj.put("startTime", session.getStartTime());
                obj.put("endTime", session.getEndTime());
                obj.put("notes", session.getNotes());
                obj.put("isCompleted", session.isCompleted());
                jsonArray.put(obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_SESSIONS, jsonArray.toString()).apply();
    }
}