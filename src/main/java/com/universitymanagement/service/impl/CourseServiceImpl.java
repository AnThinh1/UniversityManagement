package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateCourseRequest;
import com.universitymanagement.dto.request.UpdateCourseRequest;
import com.universitymanagement.model.Course;
import com.universitymanagement.model.Course.CourseStatus;
import com.universitymanagement.model.Department;
import com.universitymanagement.repository.CourseRepository;
import com.universitymanagement.repository.DepartmentRepository;
import com.universitymanagement.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepo;
    private final DepartmentRepository departmentRepo;

    public CourseServiceImpl(
            CourseRepository courseRepo,
            DepartmentRepository departmentRepo
    ) {
        this.courseRepo = courseRepo;
        this.departmentRepo = departmentRepo;
    }

    @Override
    public Course create(CreateCourseRequest req) {

        if (courseRepo.existsById(req.getCourseId())) {
            throw new RuntimeException("Course already exists");
        }

        Department department = departmentRepo.findById(req.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Course course = new Course();
        course.setCourseId(req.getCourseId());
        course.setName(req.getName());
        course.setType(req.getType());
        course.setCredit(req.getCredit());
        course.setMinStudents(req.getMinStudents());
        course.setMaxStudents(req.getMaxStudents());
        course.setTotalHours(req.getTotalHours());

        course.setTheoryLessons(req.getTheoryLessons());
        course.setPracticeLessons(req.getPracticeLessons());
        course.setHomeworkLessons(req.getHomeworkLessons());
        course.setSelfStudyLessons(req.getSelfStudyLessons());
        course.setGroupDiscussionLessons(req.getGroupDiscussionLessons());

        course.setDepartment(department);
        course.setProgram(req.getProgram());
        course.setConditions(req.getConditions());


        course.setStatus(CourseStatus.ACTIVE);

        return courseRepo.save(course);
    }

    @Override
    public Course update(String courseId, UpdateCourseRequest req) {

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (req.getName() != null) course.setName(req.getName());
        if (req.getType() != null) course.setType(req.getType());
        if (req.getCredit() != null) course.setCredit(req.getCredit());
        if (req.getMinStudents() != null) course.setMinStudents(req.getMinStudents());
        if (req.getMaxStudents() != null) course.setMaxStudents(req.getMaxStudents());
        if (req.getTotalHours() != null) course.setTotalHours(req.getTotalHours());

        if (req.getTheoryLessons() != null) course.setTheoryLessons(req.getTheoryLessons());
        if (req.getPracticeLessons() != null) course.setPracticeLessons(req.getPracticeLessons());
        if (req.getHomeworkLessons() != null) course.setHomeworkLessons(req.getHomeworkLessons());
        if (req.getSelfStudyLessons() != null) course.setSelfStudyLessons(req.getSelfStudyLessons());
        if (req.getGroupDiscussionLessons() != null) {
            course.setGroupDiscussionLessons(req.getGroupDiscussionLessons());
        }

        if (req.getProgram() != null) course.setProgram(req.getProgram());
        if (req.getConditions() != null) course.setConditions(req.getConditions());


        if (req.getStatus() != null) {
            course.setStatus(req.getStatus());
        }

        return courseRepo.save(course);
    }

    @Override
    public Course findById(String courseId) {
        return courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public List<Course> findAll() {
        return courseRepo.findAll();
    }

    @Override
    public void deactivate(String courseId) {
        Course course = findById(courseId);


        course.setStatus(CourseStatus.INACTIVE);

        courseRepo.save(course);
    }
}
