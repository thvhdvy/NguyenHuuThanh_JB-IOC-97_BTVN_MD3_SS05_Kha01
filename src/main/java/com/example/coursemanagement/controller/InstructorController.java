package com.example.coursemanagement.controller;


import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.InstructorCreateRequest;
import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.service.InstructorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor found", instructorService.findAllInstructors()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.findInstructorById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor found", instructor));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@Valid @RequestBody InstructorCreateRequest request){
        instructorService.createInstructor(request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Instructor created", null));
    }
}
