package com.universitymanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "grade")
@Getter
@Setter
public class Grade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ===== ĐIỂM THÀNH PHẦN =====
    private Double attendanceScore;
    private Double midtermScore;
    private Double finalExamScore;
    private Double practiceScore;
    private Double assignmentScore;

    // ===== ĐIỂM TỔNG =====
    private Double score10;   // hệ 10
    private Double score4;    // hệ 4

    @Enumerated(EnumType.STRING)
    private GradeLetter letter;

    @Enumerated(EnumType.STRING)
    private PassStatus passStatus;

    private LocalDateTime gradedAt = LocalDateTime.now();

    // ===== QUAN HỆ =====
    @OneToOne
    @JoinColumn(name = "enrollment_id", unique = true)
    private Enrollment enrollment;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "lecturer_id")
    private Lecturer lecturer;

    public enum PassStatus {
        PASS, FAIL
    }

    public enum GradeLetter {
        A, B_PLUS, B, C_PLUS, C, D_PLUS, D, F
    }
}