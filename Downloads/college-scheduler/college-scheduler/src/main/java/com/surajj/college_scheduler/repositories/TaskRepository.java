package com.surajj.college_scheduler.repositories;

import com.surajj.college_scheduler.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
