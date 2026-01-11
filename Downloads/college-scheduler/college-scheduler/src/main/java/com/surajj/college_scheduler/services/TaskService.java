package com.surajj.college_scheduler.services;

import com.surajj.college_scheduler.Task;
import com.surajj.college_scheduler.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository repository;

    public List<Task> getAll(String sortBy){
        return repository.findAll(resolveSort(sortBy));
    }
    public Task create(Task task){
        task.setCompleted(false);
        return repository.save(task);
    }

    public void  delete(Long id){
        repository.deleteById(id);
    }

    private Sort resolveSort(String sortBy){
        return switch(sortBy){
            case "name" -> Sort.by("name");
            case "course" -> Sort.by("course");
            default -> Sort.by("dueDate");
        };
    }
}
