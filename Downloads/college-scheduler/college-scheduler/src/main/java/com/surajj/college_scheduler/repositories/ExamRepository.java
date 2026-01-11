package com.surajj.college_scheduler.repositories;

import com.surajj.college_scheduler.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepository extends JpaRepository<Exam, Long> {
}
