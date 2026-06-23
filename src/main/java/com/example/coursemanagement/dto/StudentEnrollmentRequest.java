package com.example.coursemanagement.dto;

import jakarta.validation.constraints.NotNull;

public class StudentEnrollmentRequest {
    @NotNull
    private int studentId;
    @NotNull
    private int courseId;

    public StudentEnrollmentRequest() {

    }

    public StudentEnrollmentRequest(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }


    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}
