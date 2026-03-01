package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateCourseRequest;
import com.universitymanagement.dto.request.UpdateCourseRequest;
import com.universitymanagement.model.Course;

import java.util.List;

public interface CourseService {

    Course create(CreateCourseRequest req);

    Course update(String courseId, UpdateCourseRequest req);

    Course findById(String courseId);

    List<Course> findAll();

    void deactivate(String courseId);
}
