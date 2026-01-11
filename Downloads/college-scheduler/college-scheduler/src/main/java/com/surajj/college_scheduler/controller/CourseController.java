package com.surajj.college_scheduler.controller;

import com.surajj.college_scheduler.Course;
import com.surajj.college_scheduler.repositories.CourseRepository;
import com.surajj.college_scheduler.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;

    @GetMapping
    public List<Course> getCourses(){
        return service.getAll();
    }
    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return service.create(course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id){
        service.delete(id);
    }




}
