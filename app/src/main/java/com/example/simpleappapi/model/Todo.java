package com.example.simpleappapi.model;

public class Todo {

    private int id;
    private String title;
    private boolean completed;

    // constructeur pour POST
    public Todo(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public Todo() {
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
