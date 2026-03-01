package com.universitymanagement.dto.response;

import com.universitymanagement.model.Course;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponse {

    private String courseId;
    private String name;
    private Course.CourseType type;
    private Integer credit;

    private Integer minStudents;
    private Integer maxStudents;
    private Integer totalHours;

    private Integer theoryLessons;
    private Integer practiceLessons;
    private Integer homeworkLessons;
    private Integer selfStudyLessons;
    private Integer groupDiscussionLessons;

    private Course.CourseStatus status;

    // department (rút gọn)
    private String departmentId;
    private String departmentName;

    private String program;
    private String conditions;
}
