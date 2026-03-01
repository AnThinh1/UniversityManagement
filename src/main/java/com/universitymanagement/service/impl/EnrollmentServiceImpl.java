package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.RegisterEnrollmentRequest;
import com.universitymanagement.model.*;
import com.universitymanagement.model.ClassSection.ClassSectionStatus;
import com.universitymanagement.model.Enrollment.EnrollmentStatus;
import com.universitymanagement.model.Enrollment.EnrollmentType;
import com.universitymanagement.repository.*;
import com.universitymanagement.service.EnrollmentService;
import com.universitymanagement.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final ClassSectionRepository classSectionRepo;
    private final UserService userService;

    public EnrollmentServiceImpl(
            EnrollmentRepository enrollmentRepo,
            StudentRepository studentRepo,
            ClassSectionRepository classSectionRepo,
            UserService userService
    ) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.classSectionRepo = classSectionRepo;
        this.userService = userService;
    }

    // =====================================================
    // ADMIN / STAFF
    // =====================================================
    @Override
    public Enrollment register(RegisterEnrollmentRequest req) {

        if (req.getStudentId() == null) {
            throw new RuntimeException("studentId is required");
        }

        Student student = studentRepo.findById(req.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return registerInternal(student, req.getClassSectionId());
    }

    // =====================================================
    // STUDENT
    // =====================================================
    @Override
    public Enrollment registerMe(RegisterEnrollmentRequest req) {

        User user = userService.getCurrentUser();

        if (user.getStudent() == null) {
            throw new RuntimeException("Current user is not a student");
        }

        Student student = user.getStudent();
        return registerInternal(student, req.getClassSectionId());
    }

    // =====================================================
    // LOGIC CHUNG (CORE)
    // =====================================================
    private Enrollment registerInternal(Student student, String classSectionId) {

        ClassSection section = classSectionRepo.findById(classSectionId)
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));

        // 1️⃣ lớp phải OPEN
        if (section.getStatus() != ClassSectionStatus.OPEN) {
            throw new RuntimeException("Class section is not open");
        }

        // 2️⃣ không đăng ký trùng
        enrollmentRepo
                .findByStudentAndClassSectionAndStatus(
                        student,
                        section,
                        EnrollmentStatus.REGISTERED
                )
                .ifPresent(e -> {
                    throw new RuntimeException("Student already registered in this class section");
                });

        // 3️⃣ check sĩ số
        if (section.getCurrentStudents() >= section.getMaxCapacity()) {
            throw new RuntimeException("Class section is full");
        }

        // 4️⃣ xác định type
        EnrollmentType type = determineEnrollmentType(student, section.getCourse());

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setClassSection(section);
        enrollment.setCourse(section.getCourse());
        enrollment.setSemester(section.getSemester());
        enrollment.setYear(section.getYear());
        enrollment.setStatus(EnrollmentStatus.REGISTERED);
        enrollment.setType(type);

        section.setCurrentStudents(section.getCurrentStudents() + 1);
        classSectionRepo.save(section);

        return enrollmentRepo.save(enrollment);
    }

    private EnrollmentType determineEnrollmentType(Student student, Course course) {

        boolean hasRegisteredBefore =
                enrollmentRepo.existsByStudentAndCourseAndStatus(
                        student,
                        course,
                        EnrollmentStatus.REGISTERED
                );

        if (!hasRegisteredBefore) {
            return EnrollmentType.FIRST_TIME;
        }

        // ⏳ chưa có Grade → coi là học lại
        return EnrollmentType.RETAKE;
    }

    // =====================================================
    // CANCEL
    // =====================================================
    @Override
    public void cancel(String studentId, String classSectionId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        cancelInternal(student, classSectionId);
    }

    @Override
    public void cancelMe(String classSectionId) {

        User user = userService.getCurrentUser();

        if (user.getStudent() == null) {
            throw new RuntimeException("Current user is not a student");
        }

        cancelInternal(user.getStudent(), classSectionId);
    }

    private void cancelInternal(Student student, String classSectionId) {

        ClassSection section = classSectionRepo.findById(classSectionId)
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));

        Enrollment enrollment = enrollmentRepo
                .findByStudentAndClassSection(student, section)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        if (enrollment.getStatus() == EnrollmentStatus.CANCELLED) return;

        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepo.save(enrollment);

        section.setCurrentStudents(section.getCurrentStudents() - 1);
        classSectionRepo.save(section);
    }

    // =====================================================
    // QUERY
    // =====================================================
    @Override
    public List<Enrollment> getByStudent(String studentId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return enrollmentRepo.findByStudent(student);
    }

    @Override
    public List<Enrollment> getMyEnrollments() {

        User user = userService.getCurrentUser();

        if (user.getStudent() == null) {
            throw new RuntimeException("Current user is not a student");
        }

        return enrollmentRepo.findByStudent(user.getStudent());
    }


}