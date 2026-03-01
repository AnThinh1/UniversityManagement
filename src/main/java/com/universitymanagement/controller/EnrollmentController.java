package com.universitymanagement.controller;

import com.universitymanagement.dto.response.EnrollmentResponse;
import com.universitymanagement.dto.request.RegisterEnrollmentRequest;
import com.universitymanagement.mapper.EnrollmentMapper;
import com.universitymanagement.model.Enrollment;
import com.universitymanagement.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // ================= ADMIN / STAFF =================

    @PostMapping
    public ResponseEntity<EnrollmentResponse> registerForStudent(
            @RequestBody RegisterEnrollmentRequest req
    ) {
        Enrollment e = enrollmentService.register(req);
        return ResponseEntity.ok(EnrollmentMapper.toResponse(e));
    }

    @DeleteMapping
    public ResponseEntity<Void> cancelForStudent(
            @RequestParam String studentId,
            @RequestParam String classSectionId
    ) {
        enrollmentService.cancel(studentId, classSectionId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/student/{studentId}")
    public List<EnrollmentResponse> getByStudent(@PathVariable String studentId) {
        return enrollmentService.getByStudent(studentId)
                .stream()
                .map(EnrollmentMapper::toResponse)
                .toList();
    }

    // ================= STUDENT =================

    @PostMapping("/me")
    public ResponseEntity<EnrollmentResponse> registerMe(
            @RequestBody RegisterEnrollmentRequest req
    ) {
        Enrollment e = enrollmentService.registerMe(req);
        return ResponseEntity.ok(EnrollmentMapper.toResponse(e));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> cancelMe(
            @RequestParam String classSectionId
    ) {
        enrollmentService.cancelMe(classSectionId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me")
    public List<EnrollmentResponse> getMyEnrollments() {
        return enrollmentService.getMyEnrollments()
                .stream()
                .map(EnrollmentMapper::toResponse)
                .toList();
    }
}
