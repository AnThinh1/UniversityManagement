package com.universitymanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "course")
public class Course {

    @Id
    @Column(name = "course_id", length = 50)
    private String courseId;

    private String name;
    public enum CourseType {
        THEORY,
        PRACTICE,
        THEORY_PRACTICE,
        INTERNSHIP
    }
    @Enumerated(EnumType.STRING)
    private CourseType type;

    private Integer credit;
    private Integer minStudents;
    private Integer maxStudents;
    private Integer totalHours;
    private Integer theoryLessons;
    private Integer practiceLessons;
    private Integer homeworkLessons;
    private Integer selfStudyLessons;
    private Integer groupDiscussionLessons;
    @Enumerated(EnumType.STRING)
    private CourseStatus status;

    public enum CourseStatus {
        ACTIVE,
        INACTIVE
    }

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private String program;
    private String conditions;

    // ❌
    @OneToMany(mappedBy = "course")
    @JsonIgnore
    private List<ClassSection> classSections;

    @OneToMany(mappedBy = "course")
    @JsonIgnore
    private List<LearningHistory> learningHistories;
}