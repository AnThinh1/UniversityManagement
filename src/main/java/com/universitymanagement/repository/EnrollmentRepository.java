package com.universitymanagement.repository;

import com.universitymanagement.model.Course;
import com.universitymanagement.model.Enrollment;
import com.universitymanagement.model.Student;
import com.universitymanagement.model.ClassSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    Optional<Enrollment> findByStudentAndClassSection(Student student, ClassSection classSection);
    boolean existsByStudentAndClassSection(Student student, ClassSection classSection);
    List<Enrollment> findByStudent(Student student);
    boolean existsByStudentAndCourse(Student student, Course course);
    Optional<Enrollment> findByStudentAndClassSectionAndStatus(
            Student student,
            ClassSection classSection,
            Enrollment.EnrollmentStatus status
    );
    boolean existsByStudentAndCourseAndStatus(
            Student student,
            Course course,
            Enrollment.EnrollmentStatus status
    );
    Optional<Enrollment> findById(Long id);

}
