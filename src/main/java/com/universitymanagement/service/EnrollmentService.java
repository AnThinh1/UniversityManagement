package com.universitymanagement.service;

import com.universitymanagement.dto.request.RegisterEnrollmentRequest;
import com.universitymanagement.model.Enrollment;

import java.util.List;

public interface EnrollmentService {

    Enrollment register(RegisterEnrollmentRequest req);      // admin / staff
    Enrollment registerMe(RegisterEnrollmentRequest req);    // student

    void cancel(String studentId, String classSectionId);
    void cancelMe(String classSectionId);

    List<Enrollment> getByStudent(String studentId);
    List<Enrollment> getMyEnrollments();
}
