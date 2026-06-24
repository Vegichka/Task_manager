package com.example.Task_manager;

public class Task {
    private Long id;
    private String theTask;
    private Boolean completed;

    public Task(Long id, String title, boolean completed) {
        this.id = id;
        this.theTask = title;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public String getTheTask() {
        return theTask;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTheTask(String theTask) {
        this.theTask = theTask;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
