package com.example.coursemanagement.service;

import com.example.coursemanagement.dto.StudentEnrollmentRequest;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.Student;
import com.example.coursemanagement.model.StudentEnrollment;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.repository.StudentEnrollmentRepository;
import com.example.coursemanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentEnrollmentService {
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentEnrollmentService(StudentEnrollmentRepository studentEnrollmentRepository,  StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<StudentEnrollment> findAllStudentEnrollments() {
        return studentEnrollmentRepository.findAll();
    }

    public StudentEnrollment enrollStudent(StudentEnrollmentRequest request)
    {
        Course course = courseRepository.findById((long) request.getCourseId()).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Student student = studentRepository.findById((long) request.getStudentId()).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        if(studentEnrollmentRepository.existsStudentEnrollmentByCourseAndStudent(course, student))
        {
            throw new IllegalArgumentException("Student enrollment already exists");
        }
        StudentEnrollment studentEnrollment = new StudentEnrollment();
        studentEnrollment.setStudent(student);
        studentEnrollment.setCourse(course);
        return studentEnrollmentRepository.save(studentEnrollment);
    }
}
