package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.StudentEnrollmentRequest;
import com.example.coursemanagement.model.StudentEnrollment;
import com.example.coursemanagement.service.StudentEnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-enrollments")
public class StudentEnrollmentController {
    private final StudentEnrollmentService studentEnrollmentService;

    public StudentEnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {
        return ResponseEntity.ok( new ApiResponse<>(true, "Enrollment found", studentEnrollmentService.findAllStudentEnrollments()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentEnrollment>> createEnrollment(@Valid @RequestBody StudentEnrollmentRequest request) {
        studentEnrollmentService.enrollStudent(request);
        return ResponseEntity.ok( new ApiResponse<>(true, "Student created", null));
    }

}
