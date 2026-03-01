package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateGradeRequest;
import com.universitymanagement.model.*;
import com.universitymanagement.model.Grade.GradeLetter;
import com.universitymanagement.model.Grade.PassStatus;
import com.universitymanagement.model.Enrollment.EnrollmentType;
import com.universitymanagement.repository.*;
import com.universitymanagement.service.GradeService;
import com.universitymanagement.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepo;
    private final EnrollmentRepository enrollmentRepo;
    private final LearningHistoryRepository historyRepo;
    private final UserService userService;

    public GradeServiceImpl(
            GradeRepository gradeRepo,
            EnrollmentRepository enrollmentRepo,
            LearningHistoryRepository historyRepo,
            UserService userService
    ) {
        this.gradeRepo = gradeRepo;
        this.enrollmentRepo = enrollmentRepo;
        this.historyRepo = historyRepo;
        this.userService = userService;
    }

    @Override
    public Grade createGrade(CreateGradeRequest req) {

        User user = userService.getCurrentUser();

        if (user.getLecturer() == null) {
            throw new RuntimeException("Only lecturer can enter grade");
        }

        Enrollment enrollment = enrollmentRepo.findById(req.getEnrollmentId())
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        if (gradeRepo.existsByEnrollment(enrollment)) {
            throw new RuntimeException("Grade already exists for this enrollment");
        }

        Grade grade = calculateGrade(req);
        grade.setEnrollment(enrollment);
        grade.setStudent(enrollment.getStudent());
        grade.setCourse(enrollment.getCourse());
        grade.setLecturer(user.getLecturer());

        Grade saved = gradeRepo.save(grade);

        // ===== UPDATE ENROLLMENT TYPE =====
        EnrollmentType currentType = enrollment.getType();

        if (saved.getPassStatus() == PassStatus.FAIL) {
            enrollment.setType(EnrollmentType.RETAKE);
        } else {
            if (currentType == EnrollmentType.RETAKE) {
                enrollment.setType(EnrollmentType.IMPROVEMENT);
            }
            // FIRST_TIME + PASS → giữ nguyên
        }



        // ===== CREATE LEARNING HISTORY =====
        LearningHistory history = new LearningHistory();
        history.setStudent(enrollment.getStudent());
        history.setCourse(enrollment.getCourse());
        history.setGrade(saved);
        history.setSemester(enrollment.getSemester());
        history.setYear(enrollment.getYear());
        history.setStatus(saved.getPassStatus());

        historyRepo.save(history);

        return saved;
    }

    // ================= CORE LOGIC =================
    private Grade calculateGrade(CreateGradeRequest req) {

        double total =
                req.getAttendanceScore() * 0.1 +
                        req.getMidtermScore() * 0.3 +
                        req.getFinalExamScore() * 0.4 +
                        req.getPracticeScore() * 0.1 +
                        req.getAssignmentScore() * 0.1;

        Grade g = new Grade();

        g.setAttendanceScore(req.getAttendanceScore());
        g.setMidtermScore(req.getMidtermScore());
        g.setFinalExamScore(req.getFinalExamScore());
        g.setPracticeScore(req.getPracticeScore());
        g.setAssignmentScore(req.getAssignmentScore());

        g.setScore10(total);

        if (total >= 8.5) {
            g.setScore4(4.0); g.setLetter(GradeLetter.A); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 8.0) {
            g.setScore4(3.5); g.setLetter(GradeLetter.B_PLUS); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 7.0) {
            g.setScore4(3.0); g.setLetter(GradeLetter.B); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 6.5) {
            g.setScore4(2.5); g.setLetter(GradeLetter.C_PLUS); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 5.5) {
            g.setScore4(2.0); g.setLetter(GradeLetter.C); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 5.0) {
            g.setScore4(1.5); g.setLetter(GradeLetter.D_PLUS); g.setPassStatus(PassStatus.PASS);
        } else if (total >= 4.0) {
            g.setScore4(1.0); g.setLetter(GradeLetter.D); g.setPassStatus(PassStatus.PASS);
        } else {
            g.setScore4(0.0); g.setLetter(GradeLetter.F); g.setPassStatus(PassStatus.FAIL);
        }

        return g;
    }

}
//package com.universitymanagement.service.impl;
//
//import com.universitymanagement.dto.request.CreateGradeRequest;
//import com.universitymanagement.model.*;
//import com.universitymanagement.model.Grade.GradeLetter;
//import com.universitymanagement.model.Grade.PassStatus;
//import com.universitymanagement.model.Enrollment.EnrollmentType;
//import com.universitymanagement.repository.*;
//import com.universitymanagement.service.GradeService;
//import com.universitymanagement.service.UserService;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//@Service
//@Transactional
//public class GradeServiceImpl implements GradeService {
//
//    private final GradeRepository gradeRepo;
//    private final EnrollmentRepository enrollmentRepo;
//    private final LearningHistoryRepository historyRepo;
//    private final UserService userService;
//
//    public GradeServiceImpl(
//            GradeRepository gradeRepo,
//            EnrollmentRepository enrollmentRepo,
//            LearningHistoryRepository historyRepo,
//            UserService userService
//    ) {
//        this.gradeRepo = gradeRepo;
//        this.enrollmentRepo = enrollmentRepo;
//        this.historyRepo = historyRepo;
//        this.userService = userService;
//    }
//
//    // ================= CREATE GRADE =================
//    @Override
//    public Grade createGrade(CreateGradeRequest req) {
//
//        // 1️⃣ Validate lecturer
//        User currentUser = userService.getCurrentUser();
//        if (currentUser.getLecturer() == null) {
//            throw new RuntimeException("Only lecturer can enter grade");
//        }
//
//        // 2️⃣ Get enrollment
//        Enrollment enrollment = enrollmentRepo.findById(req.getEnrollmentId())
//                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
//
//        // 3️⃣ Prevent duplicate grade
//        if (gradeRepo.existsByEnrollment(enrollment)) {
//            throw new RuntimeException("Grade already exists for this enrollment");
//        }
//
//        // 4️⃣ Calculate grade
//        Grade grade = calculateGrade(req);
//        grade.setEnrollment(enrollment);
//        grade.setStudent(enrollment.getStudent());
//        grade.setCourse(enrollment.getCourse());
//        grade.setLecturer(currentUser.getLecturer());
//
//        // 5️⃣ Save grade
//        Grade saved = gradeRepo.save(grade);
//
//        // 6️⃣ Update enrollment type
//        updateEnrollmentType(enrollment, saved.getPassStatus());
//
//        // 7️⃣ Create learning history
//        createLearningHistory(enrollment, saved);
//
//        return saved;
//    }
//
//    // ================= CALCULATE LOGIC =================
//    private Grade calculateGrade(CreateGradeRequest req) {
//
//        double total =
//                req.getAttendanceScore() * 0.1 +
//                        req.getMidtermScore() * 0.3 +
//                        req.getFinalExamScore() * 0.4 +
//                        req.getPracticeScore() * 0.1 +
//                        req.getAssignmentScore() * 0.1;
//
//        Grade g = new Grade();
//
//        g.setAttendanceScore(req.getAttendanceScore());
//        g.setMidtermScore(req.getMidtermScore());
//        g.setFinalExamScore(req.getFinalExamScore());
//        g.setPracticeScore(req.getPracticeScore());
//        g.setAssignmentScore(req.getAssignmentScore());
//
//        g.setScore10(total);
//
//        if (total >= 8.5) {
//            g.setScore4(4.0); g.setLetter(GradeLetter.A); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 8.0) {
//            g.setScore4(3.5); g.setLetter(GradeLetter.B_PLUS); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 7.0) {
//            g.setScore4(3.0); g.setLetter(GradeLetter.B); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 6.5) {
//            g.setScore4(2.5); g.setLetter(GradeLetter.C_PLUS); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 5.5) {
//            g.setScore4(2.0); g.setLetter(GradeLetter.C); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 5.0) {
//            g.setScore4(1.5); g.setLetter(GradeLetter.D_PLUS); g.setPassStatus(PassStatus.PASS);
//        } else if (total >= 4.0) {
//            g.setScore4(1.0); g.setLetter(GradeLetter.D); g.setPassStatus(PassStatus.PASS);
//        } else {
//            g.setScore4(0.0); g.setLetter(GradeLetter.F); g.setPassStatus(PassStatus.FAIL);
//        }
//
//        return g;
//    }
//
//    // ================= UPDATE ENROLLMENT TYPE =================
//    private void updateEnrollmentType(Enrollment enrollment, PassStatus status) {
//
//        EnrollmentType currentType = enrollment.getType();
//
//        if (status == PassStatus.FAIL) {
//            enrollment.setType(EnrollmentType.RETAKE);
//        } else {
//            if (currentType == EnrollmentType.RETAKE) {
//                enrollment.setType(EnrollmentType.IMPROVEMENT);
//            }
//        }
//
//        enrollmentRepo.save(enrollment);
//    }
//
//    // ================= CREATE LEARNING HISTORY =================
//    private void createLearningHistory(Enrollment enrollment, Grade grade) {
//
//        boolean exists = historyRepo
//                .findByStudentAndCourseAndGrade_Id(
//                        enrollment.getStudent(),
//                        enrollment.getCourse(),
//                        grade.getId()
//                ).isPresent();
//
//        if (exists) return;
//
//        LearningHistory history = new LearningHistory();
//        history.setStudent(enrollment.getStudent());
//        history.setCourse(enrollment.getCourse());
//        history.setGrade(grade);
//        history.setSemester(enrollment.getSemester());
//        history.setYear(enrollment.getYear());
//        history.setStatus(grade.getPassStatus());
//
//        historyRepo.save(history);
//    }
//}