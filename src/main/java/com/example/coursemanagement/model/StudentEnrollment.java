package com.example.coursemanagement.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "student_enrollments")
public class StudentEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(nullable = false)
    private LocalDateTime enrollAt;

    public StudentEnrollment() {
    }

    public StudentEnrollment(Student student, Course course, LocalDateTime enrollAt) {
        this.student = student;
        this.course = course;
        this.enrollAt = enrollAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public LocalDateTime getEnrollAt() {
        return enrollAt;
    }
    public void setEnrollAt(LocalDateTime enrollAt) {
        this.enrollAt = enrollAt;
    }
}
