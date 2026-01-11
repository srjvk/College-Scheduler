package com.surajj.college_scheduler.services;

import com.surajj.college_scheduler.Course;
import com.surajj.college_scheduler.repositories.CourseRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository repository;

    public List<Course> getAll(){
        return repository.findAll();
    }

    public Course create(Course course){
        return repository.save(course);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
