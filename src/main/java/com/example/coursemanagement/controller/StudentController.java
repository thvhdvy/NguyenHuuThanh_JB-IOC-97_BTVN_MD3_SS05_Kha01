package com.example.coursemanagement.controller;


import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.StudentCreateRequest;
import com.example.coursemanagement.model.Student;
import com.example.coursemanagement.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> findAllStudents() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Student found", studentService.findAllStudents()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> findStudentById(@PathVariable long id) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Student found", studentService.findStudentById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentCreateRequest request) {
        studentService.createStudent(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Student created", null));
    }
}
