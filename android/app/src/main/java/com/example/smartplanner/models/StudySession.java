package com.example.smartplanner.models;

import java.util.UUID;

public class StudySession {
    private String id;
    private String subjectId;
    private String subjectName;
    private long startTime;
    private long endTime;
    private String notes;
    private boolean isCompleted;

    public StudySession() {
        this.id = UUID.randomUUID().toString();
        this.isCompleted = false;
    }

    public StudySession(String subjectId, String subjectName, long startTime, long endTime) {
        this.id = UUID.randomUUID().toString();
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.notes = "";
        this.isCompleted = false;
    }

    // Getters
    public String getId() { return id; }
    public String getSubjectId() { return subjectId; }
    public String getSubjectName() { return subjectName; }
    public long getStartTime() { return startTime; }
    public long getEndTime() { return endTime; }
    public String getNotes() { return notes; }
    public boolean isCompleted() { return isCompleted; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }
    public void setStartTime(long startTime) { this.startTime = startTime; }
    public void setEndTime(long endTime) { this.endTime = endTime; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    public int getDurationMinutes() {
        return (int) ((endTime - startTime) / (1000 * 60));
    }
}