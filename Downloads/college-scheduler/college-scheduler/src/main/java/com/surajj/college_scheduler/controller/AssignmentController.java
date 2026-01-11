package com.surajj.college_scheduler.controller;

import com.surajj.college_scheduler.Assignment;
import com.surajj.college_scheduler.services.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final AssignmentService service;

    @GetMapping
    public List<Assignment> getAll(){
        return service.getAll();
    }

    @PostMapping
    public Assignment create(@RequestBody Assignment assignment){
        return service.create(assignment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
