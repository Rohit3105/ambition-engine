package com.example.task_manager;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // This tells Spring Boot to create a table in the database for this class
public class Task {

    @Id // Marks this as the unique ID for each task
    @GeneratedValue(strategy = GenerationType.AUTO) // Automatically assigns 1, 2, 3...
    private Long id;

    private String title;
    private String priority;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Add Getter and Setter
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }// This will store "High", "Medium", or "Low"

    // Add these Getter and Setter methods below your existing ones
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    private boolean completed;

    // Standard "No-Argument" Constructor (Required by JPA)
    public Task() {}

    // Constructor to make creating tasks easier
    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    // Getters and Setters (IntelliJ tip: Press Alt + Insert to generate these!)
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
