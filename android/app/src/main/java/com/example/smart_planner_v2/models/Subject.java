package com.example.smart_planner_v2.models;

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
    }

    public Subject(String name, String color) {
        this();
        this.name = name;
        this.color = color;
        this.totalStudyHours = 0;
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