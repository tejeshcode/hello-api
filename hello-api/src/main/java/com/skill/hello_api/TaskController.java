package com.skill.hello_api;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@RestController
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service){this.service = service;}

    @GetMapping("/tasks")
    public List<Task> getAll(){return service.getAll();}

    @GetMapping("/tasks/{id}")
    public ResponseEntity<Task> get(@PathVariable int id){
        return service.getById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> create(@Valid @RequestBody TaskRequest input){

        Task saved = service.create(new Task(null, input.title(), input.done()));
        return ResponseEntity.created(URI.create("/tasks/" +saved.id())).body(saved);
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> update(@PathVariable int id,@Valid @RequestBody TaskRequest input){
        return service.update(id,new Task(null, input.title(), input.done())).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id){
        return service.delete(id) ? ResponseEntity.noContent().build()
                                  : ResponseEntity.notFound().build();
    }



//    private final List<Task> tasks = new ArrayList<>(List.of(
//            new Task(1,"Learn Spring",false),
//            new Task(2,"Learn Trade",false)));
//    private int nextId = 3;
//
//    @GetMapping("/tasks")
//    public List<Task> getAll(){
//        return tasks;
//    }
//
//    @GetMapping("/tasks/{id}")
//    public ResponseEntity<Task> getTaskNew(@PathVariable int id){
//        return tasks.stream()
//                .filter(t -> t.id().equals(id))
//                .findFirst()
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping("/tasks")
//    public ResponseEntity<Task> create(@RequestBody Task input){
//        Logger log = Logger.getLogger("here");
//        Task saved = new Task(nextId++,input.title(),input.done());
//        tasks.add(saved);
//        return ResponseEntity.created(URI.create("/tasks" + saved.id())).body(saved);
//    }
//
//    @PutMapping("/tasks/{id}")
//    public ResponseEntity<Task> update(@PathVariable int id,@RequestBody Task input){
//        for(int i = 0; i < tasks.size() ; i++){
//            if(tasks.get(i).id().equals(id)){
//                Task updated = new Task(id, input.title(), input.done());
//                tasks.set(i,updated);
//                return ResponseEntity.ok(updated);
//            }
//        }
//        return ResponseEntity.notFound().build();
//
//
//    }
//
//    @DeleteMapping("/tasks/{id}")
//    public ResponseEntity<Void> delete(@PathVariable int id){
//        boolean removed = tasks.removeIf(t->t.id().equals(id));
//        return removed
//                ? ResponseEntity.noContent().build()
//                :ResponseEntity.notFound().build();
//
//    }

//    @GetMapping("/task/{id}")
//    public ResponseEntity<List<Task1>> getTask(@PathVariable int id){
//        List<Task1> ids = new ArrayList<>();
//        int count = 0;
//        ids.add(new Task1(1,"Learn Spring",false));
//        ids.add(new Task1(2,"Learn Trade",false));
//
//            if( id !=1 && id != 2){
//                return ResponseEntity.notFound().build();
//            }
//        return ResponseEntity.ok(ids);
//        //new Task(2,"Learn Spring1",false)
//    }
}
