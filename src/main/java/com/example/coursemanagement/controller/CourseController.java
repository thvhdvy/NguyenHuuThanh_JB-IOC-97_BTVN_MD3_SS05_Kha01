package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.*;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.model.StudentEnrollment;
import com.example.coursemanagement.service.CourseService;
import jakarta.validation.Valid;
import org.apache.juli.logging.Log;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getAllCourses(
            @RequestParam (required = false, defaultValue = "0") int page,
            @RequestParam (required = false, defaultValue = "10") int size,
            @RequestParam (required = false, defaultValue = "id") String sortBy,
            @RequestParam (required = false, defaultValue = "DESC") String direction){
        if(page < 0) {page = 0;}
        if(size < 0) {size = 10;}

        Sort.Direction sortDir;
        try {
            sortDir = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException e) {
            sortDir = Sort.Direction.DESC;
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Course found", courseService.getPagedCourses(page, size, sortBy, sortDir)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseById(@PathVariable Long id){
        CourseResponse course = courseService.findCourseById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Course found", course));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CourseResponse>> addCourse(@Valid @RequestBody CourseCreateRequest request){
        return ResponseEntity.ok(new ApiResponse<>(true, "Course created", courseService.createCourse(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseUpdateRequest request){

        return ResponseEntity.ok(new ApiResponse<>(true, "Course updated", courseService.updateCourse(id, request)));
    }
    // Xuat sac 02
    @PostMapping("/{courseId}/enrollments")
    public ResponseEntity<ApiResponse<CourseEnrollmentResponse>> enrollCourse(@PathVariable Long courseId, @Valid @RequestBody CourseEnrollmentRequest request){
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrollment successfully", courseService.enrollCourse(courseId, request)));
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    public ResponseEntity<Void> deleteStudentFromCourse(@PathVariable Long courseId, @PathVariable Long studentId){
        CourseDropoutRequest courseDropoutRequest = new CourseDropoutRequest(studentId);
        courseService.deleteStudentFromCourse(courseId, courseDropoutRequest);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{courseId}/enrollments/students")
    public ResponseEntity<ApiResponse<List<StudentResponse>>> getStudentsFromCourse(@PathVariable Long courseId, @RequestParam String search){
        if(courseService.searchStudentInCourse(courseId, search).isEmpty())
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new ApiResponse<>(true, "Students found", courseService.searchStudentInCourse(courseId, search)));
    }
}
