package com.example.coursemanagement.service;


import com.example.coursemanagement.dto.*;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.*;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.repository.InstructorRepository;
import com.example.coursemanagement.repository.StudentEnrollmentRepository;
import com.example.coursemanagement.repository.StudentRepository;
import jakarta.validation.Valid;
import org.hibernate.sql.model.internal.OptionalTableInsert;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;

    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository, StudentEnrollmentRepository studentEnrollmentRepository,  StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
    }

    public List<CourseResponse> findAllCourses() {
        return courseRepository.findAll().stream().map(
                course -> new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getStatus(),
                        new CourseInstructorResponse(
                                course.getInstructor().getId(),
                                course.getInstructor().getName()
                                )
                )).toList();
    }


    public CourseResponse findCourseById(Long id) {
        return courseRepository.findById(id).map(
                course -> new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getStatus(),
                        new CourseInstructorResponse(
                                course.getInstructor().getId(),
                                course.getInstructor().getName()
                        )
                )
        ).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    public CourseResponse createCourse(CourseCreateRequest request)
    {
        if (courseRepository.existsByTitle(request.getTitle())) {
            throw new IllegalArgumentException("Title already exists");
        }

        Instructor instructor = instructorRepository.findById((long) request.getInstructorId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Instructor not found"
                                ));

        Course course = new Course();

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());

        course.setInstructor(instructor);

        courseRepository.save(course);

        return new CourseResponse(course.getId(), course.getTitle(), course.getStatus(),
                new CourseInstructorResponse(course.getInstructor().getId(), course.getInstructor().getName()));
    }

    public CourseResponse updateCourse(Long id, CourseUpdateRequest request)
    {
        Instructor instructor = instructorRepository.findById((long) request.getInstructorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Instructor not found"
                        ));

        Course course = courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Course existing =
                courseRepository.findByTitle(
                        request.getTitle()
                );

        if (existing != null &&
                existing.getId() != id) {

            throw new IllegalArgumentException(
                    "Title already exists"
            );
        }

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);
        courseRepository.save(course);
        return new CourseResponse(course.getId(), course.getTitle(), course.getStatus(),
                new CourseInstructorResponse(course.getInstructor().getId(), course.getInstructor().getName()));
    }


    public CourseEnrollmentResponse enrollCourse(Long courseId, @Valid CourseEnrollmentRequest request) {
        if(!courseRepository.existsByIdAndStatus(courseId, CourseStatus.ACTIVE)) {
            throw new IllegalArgumentException("Course not active!");
        }
        if(studentEnrollmentRepository.existsByCourseIdAndStudentId(courseId, request.getStudentId())) {
            throw new IllegalArgumentException("Student already in course!");
        }
        Optional<Student> student = studentRepository.findById((long) request.getStudentId());
        if(student.isEmpty()) {
            throw new ResourceNotFoundException("Student not found!");
        }
        Optional<Course> course = courseRepository.findById(courseId);
        if(course.isEmpty()) {
            throw new ResourceNotFoundException("Course not found!");
        }
        StudentEnrollment studentEnrollment = new StudentEnrollment();
        studentEnrollment.setStudent(student.get());
        studentEnrollment.setCourse(course.get());
        studentEnrollment.setEnrollAt(LocalDateTime.now());
        studentEnrollmentRepository.save(studentEnrollment);
        return new CourseEnrollmentResponse(studentEnrollment.getStudent().getId(), studentEnrollment.getCourse().getId(), studentEnrollment.getEnrollAt());
    }


    public void deleteStudentFromCourse(Long courseId, CourseDropoutRequest request) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found"
                        ));

        if (course.getStatus() != CourseStatus.ACTIVE) {
            throw new IllegalArgumentException(
                    "Course not active"
            );
        }
        studentRepository.findById(request.getStudentId()).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        StudentEnrollment enrollment = studentEnrollmentRepository.findByStudentIdAndCourseId(request.getStudentId(), courseId).orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
        studentEnrollmentRepository.delete(enrollment);
    }

    public List<StudentResponse> searchStudentInCourse(Long courseId, String search) {
        List<StudentEnrollment> enrollments = studentEnrollmentRepository.findByCourseId(courseId);
        return enrollments.stream()
                .map(StudentEnrollment::getStudent)
                .filter(s -> s.getName().toLowerCase().contains(search.toLowerCase())
                || s.getEmail().toLowerCase().contains(search.toLowerCase()))
                .map(StudentResponse::mapFromStudent)
                .toList();
    }

    public List<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        Pageable pageable = PageRequest.of(page, size, direction, sortBy);
        Page<Course> response = courseRepository.findAll(pageable);
        return response.stream().map(
                course -> new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getStatus(),
                        new CourseInstructorResponse(course.getInstructor().getId(), course.getInstructor().getName())
                )
        ).toList();
    }
}
