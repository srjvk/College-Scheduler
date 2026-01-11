package com.surajj.college_scheduler.services;

import com.surajj.college_scheduler.Assignment;
import com.surajj.college_scheduler.repositories.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {
    private final AssignmentRepository repository;

    public List<Assignment> getAll(){
        return repository.findAll();
    }

    public Assignment create(Assignment assignment){
        return repository.save(assignment);
    }
    public void delete(Long id){
        repository.deleteById(id);
    }

}
