package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.CourseStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByTitle(String title);

    Course findByTitle(String title);

    boolean existsByIdAndStatus(Long id, CourseStatus status);

}
