package com.example.coursemanagement.dto;

import com.example.coursemanagement.model.CourseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CourseUpdateRequest {

    @NotBlank
    private String title;

    @NotNull
    private CourseStatus status;

    @NotNull
    private int instructorId;


    public CourseUpdateRequest() {
    }

    public CourseUpdateRequest(String title, CourseStatus status, int instructorId) {
        this.title = title;
        this.status = status;
        this.instructorId = instructorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }
}
