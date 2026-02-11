package com.example.question5_task_api.controller;

import com.example.question5_task_api.model.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private List<Task> tasks=new ArrayList<>();

    public TaskController(){
        tasks.add(new Task(1L,"Study","Study Spring Boot",false,"HIGH","2026-02-20"));
        tasks.add(new Task(2L,"Assignment","Finish API project",false,"HIGH","2026-02-15"));
        tasks.add(new Task(3L,"Shopping","Buy groceries",true,"LOW","2026-02-12"));
        tasks.add(new Task(4L,"Workout","Gym session",false,"MEDIUM","2026-02-14"));
        tasks.add(new Task(5L,"Meeting","Group discussion",true,"MEDIUM","2026-02-18"));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTask(@PathVariable Long taskId){
        for(Task t:tasks)
            if(t.getTaskId().equals(taskId))
                return ResponseEntity.ok(t);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/status")
    public ResponseEntity<List<Task>> getByStatus(@RequestParam boolean completed){
        List<Task> result=new ArrayList<>();
        for(Task t:tasks)
            if(t.isCompleted()==completed)
                result.add(t);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getByPriority(@PathVariable String priority){
        List<Task> result=new ArrayList<>();
        for(Task t:tasks)
            if(t.getPriority().equalsIgnoreCase(priority))
                result.add(t);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        tasks.add(task);
        return ResponseEntity.status(201).body(task);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId,
                                           @RequestBody Task updated){
        for(Task t:tasks){
            if(t.getTaskId().equals(taskId)){
                t.setTitle(updated.getTitle());
                t.setDescription(updated.getDescription());
                t.setCompleted(updated.isCompleted());
                t.setPriority(updated.getPriority());
                t.setDueDate(updated.getDueDate());
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{taskId}/complete")
    public ResponseEntity<Task> markCompleted(@PathVariable Long taskId){
        for(Task t:tasks){
            if(t.getTaskId().equals(taskId)){
                t.setCompleted(true);
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId){
        for(Task t:tasks){
            if(t.getTaskId().equals(taskId)){
                tasks.remove(t);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }
}
