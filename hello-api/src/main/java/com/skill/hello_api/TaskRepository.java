package com.skill.hello_api;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>(List.of(
            new Task(1,"Learn Spring",false),
            new Task(2,"Learn Trade",false)));

    private int nextId = 3;

    public List<Task> findAll(){ return tasks;}

    public Optional<Task> findById(int id){
        return tasks.stream().filter(t-> t.id().equals(id)).findFirst();
    }

    public Task save(Task input){
        Task saved = new Task(nextId++,input.title(),input.done());
        tasks.add(saved);
        return saved;
    }

    public Optional<Task> update(int id,Task input){
        for(int i=0;i<tasks.size();i++){
            if(tasks.get(i).id().equals(id)){
                Task updated = new Task(id,input.title(),input.done());
                tasks.set(i,updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public boolean deleteById(int id){
        return tasks.removeIf(t->t.id().equals(id));
    }
}
