package com.example.coursemanagement.dto;

import jakarta.validation.constraints.NotNull;

public class CourseDropoutRequest {
    @NotNull
    private Long studentId;

    public CourseDropoutRequest() {
    }

    public CourseDropoutRequest(Long studentId) {
        this.studentId = studentId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
