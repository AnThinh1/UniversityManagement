package com.universitymanagement.dto.request;

import com.universitymanagement.model.Course.CourseType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCourseRequest {

    private String courseId;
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

    private String departmentId;

    private String program;
    private String conditions;
}
