package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateGradeRequest;
import com.universitymanagement.dto.response.GradeResponse;
import com.universitymanagement.mapper.GradeMapper;
import com.universitymanagement.model.Grade;
import com.universitymanagement.service.GradeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    // ===== LECTURER ONLY =====
    @PostMapping
    public ResponseEntity<GradeResponse> create(
            @RequestBody CreateGradeRequest req
    ) {
        Grade grade = gradeService.createGrade(req);
        return ResponseEntity.ok(GradeMapper.toResponse(grade));
    }
}
