package com.surajj.college_scheduler.repositories;

import com.surajj.college_scheduler.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
