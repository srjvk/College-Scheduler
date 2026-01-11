package com.surajj.college_scheduler.repositories;

import com.surajj.college_scheduler.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}
