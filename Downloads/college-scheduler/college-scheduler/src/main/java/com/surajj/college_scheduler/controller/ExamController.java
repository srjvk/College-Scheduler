package com.surajj.college_scheduler.controller;

import com.surajj.college_scheduler.Exam;
import com.surajj.college_scheduler.services.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService service;
    @GetMapping
    public List<Exam> getExams(
            @RequestParam(defaultValue = "dueDate") String sort
    ){
        return service.getAll(sort);
    }

    @PostMapping
    public Exam createExam(@RequestBody Exam exam){
        return service.create(exam);
    }

    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable Long id){
        service.delete(id);
    }
}
