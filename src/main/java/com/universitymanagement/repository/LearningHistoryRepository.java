package com.universitymanagement.repository;

import com.universitymanagement.model.LearningHistory;
import com.universitymanagement.model.Student;
import com.universitymanagement.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LearningHistoryRepository
        extends JpaRepository<LearningHistory, Long> {

    Optional<LearningHistory>
    findByStudentAndCourseAndGrade_Id(
            Student student,
            Course course,
            Long gradeId
    );
}