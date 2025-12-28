package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Course;

@Repository   // ⭐ REQUIRED
public interface CourseRepo extends JpaRepository<Course, Long> {
}

