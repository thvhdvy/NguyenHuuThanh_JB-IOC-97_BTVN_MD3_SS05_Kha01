package com.example.coursemanagement.service;

import com.example.coursemanagement.dto.InstructorCreateRequest;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public Instructor findInstructorById(long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Instructor not found"));
    }

    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor createInstructor(InstructorCreateRequest request) {
        if (instructorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Instructor instructor = new Instructor();
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());

        return instructorRepository.save(instructor);
    }
}
