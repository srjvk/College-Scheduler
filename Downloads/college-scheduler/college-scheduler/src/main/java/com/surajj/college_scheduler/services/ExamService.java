package com.surajj.college_scheduler.services;

import com.surajj.college_scheduler.Exam;
import com.surajj.college_scheduler.repositories.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamService {
    private final ExamRepository repository;

    public List<Exam> getAll(String sortBy){
        return repository.findAll(resolveSort(sortBy));
    }

    private Sort resolveSort(String sortBy) {
        return switch (sortBy){
            case "name" -> Sort.by("name");
            case "course" -> Sort.by("course");
            default -> Sort.by("dueDate");
        };
    }

    public Exam create(Exam exam){
        exam.setCompleted(false);
        return repository.save(exam);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }






}
