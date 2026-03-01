package com.universitymanagement.dto.request;

import com.universitymanagement.model.Course;
import com.universitymanagement.model.Course.CourseType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCourseRequest {

    private String name;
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

    private String program;
    private String conditions;
    private Course.CourseStatus status;
}
