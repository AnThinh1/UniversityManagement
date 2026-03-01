package com.universitymanagement.repository;

import com.universitymanagement.model.Enrollment;
import com.universitymanagement.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GradeRepository extends JpaRepository<Grade, Long> {

    boolean existsByEnrollment(Enrollment enrollment);
}
