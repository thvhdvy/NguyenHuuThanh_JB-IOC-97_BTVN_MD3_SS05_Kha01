package com.example.coursemanagement.repository;

import com.example.coursemanagement.dto.StudentResponse;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.Student;
import com.example.coursemanagement.model.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment, Long> {
    boolean existsStudentEnrollmentByCourseAndStudent(Course course, Student student);
    boolean existsByCourseIdAndStudentId(Long courseId, Long studentId);
    Optional<StudentEnrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);
    List<StudentEnrollment> findByCourseId(Long courseId);
}
