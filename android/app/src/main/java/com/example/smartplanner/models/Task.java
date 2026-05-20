package com.example.smartplanner.models;

import java.util.UUID;

public class Task {
    private String id;
    private String title;
    private String description;
    private String subject;
    private long dueDate;
    private int priority; // 1 = Low, 2 = Medium, 3 = High
    private boolean isCompleted;
    private long createdAt;

    public Task() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
        this.isCompleted = false;
    }

    public Task(String title, String description, String subject, long dueDate, int priority) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.subject = subject;
        this.dueDate = dueDate;
        this.priority = priority;
        this.isCompleted = false;
        this.createdAt = System.currentTimeMillis();
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSubject() { return subject; }
    public long getDueDate() { return dueDate; }
    public int getPriority() { return priority; }
    public boolean isCompleted() { return isCompleted; }
    public long getCreatedAt() { return createdAt; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setDueDate(long dueDate) { this.dueDate = dueDate; }
    public void setPriority(int priority) { this.priority = priority; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public String getPriorityText() {
        switch (priority) {
            case 1: return "Low";
            case 2: return "Medium";
            case 3: return "High";
            default: return "Medium";
        }
    }
}