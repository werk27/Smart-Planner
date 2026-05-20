package com.example.smartplanner.models;

import java.util.UUID;

public class Subject {
    private String id;
    private String name;
    private String color;
    private int totalStudyHours;
    private long createdAt;

    public Subject() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
        this.totalStudyHours = 0;
    }

    public Subject(String name, String color) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.color = color;
        this.totalStudyHours = 0;
        this.createdAt = System.currentTimeMillis();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getColor() { return color; }
    public int getTotalStudyHours() { return totalStudyHours; }
    public long getCreatedAt() { return createdAt; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setColor(String color) { this.color = color; }
    public void setTotalStudyHours(int totalStudyHours) { this.totalStudyHours = totalStudyHours; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}