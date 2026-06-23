package com.example.coursemanagement.dto;

import jakarta.validation.constraints.NotNull;

public class CourseEnrollmentRequest {
    @NotNull
    private Long studentId;

    public CourseEnrollmentRequest() {
    }

    public CourseEnrollmentRequest(Long studentId) {
        this.studentId = studentId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
