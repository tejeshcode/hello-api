package com.skill.hello_api;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo){
        this.repo = repo;
    }

    public List<Task> getAll(){
        return repo.findAll();
    }

    public Optional<Task> getById(int id){
        return repo.findById(id);
    }

    public Task create(Task input){
        return repo.save(input);
    }

    public Optional<Task> update(int id,Task input){
        return repo.update(id,input);
    }

    public boolean delete(int id){
        return repo.deleteById(id);
    }


}
