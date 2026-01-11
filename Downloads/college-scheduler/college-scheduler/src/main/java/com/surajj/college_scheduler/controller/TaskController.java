package com.surajj.college_scheduler.controller;

import com.surajj.college_scheduler.Task;
import com.surajj.college_scheduler.services.TaskService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService service;

    @GetMapping
    public List<Task> getTasks(
            @RequestParam(defaultValue = "dueDate") String sort
    ){
        return service.getAll(sort);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        return service.create(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        service.delete(id);
    }




}
