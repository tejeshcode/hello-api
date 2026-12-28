package com.skill.hello_api;

public class Task1 {

    private int id;
    private String title;
    private boolean done;

    public Task1(int id, String title, boolean done){

        this.id=id;
        this.title=title;
        this.done=done;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }


}
