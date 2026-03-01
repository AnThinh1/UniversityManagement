package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateCourseRequest;
import com.universitymanagement.dto.request.UpdateCourseRequest;
import com.universitymanagement.model.Course;
import com.universitymanagement.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // ADMIN + STAFF
    @PostMapping
    public ResponseEntity<Course> create(@RequestBody CreateCourseRequest req) {
        return ResponseEntity.ok(courseService.create(req));
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<Course> update(
            @PathVariable String courseId,
            @RequestBody UpdateCourseRequest req
    ) {
        return ResponseEntity.ok(courseService.update(courseId, req));
    }

    @GetMapping
    public List<Course> getAll() {
        return courseService.findAll();
    }

    @GetMapping("/{courseId}")
    public Course getById(@PathVariable String courseId) {
        return courseService.findById(courseId);
    }

    // soft delete
    @DeleteMapping("/{courseId}")
    public ResponseEntity<Void> deactivate(@PathVariable String courseId) {
        courseService.deactivate(courseId);
        return ResponseEntity.noContent().build();
    }
}
