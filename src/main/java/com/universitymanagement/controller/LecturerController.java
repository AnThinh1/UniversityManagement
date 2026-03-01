package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateLecturerRequest;
import com.universitymanagement.dto.request.UpdateLecturerRequest;
import com.universitymanagement.model.Lecturer;
import com.universitymanagement.service.LecturerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lecturers")
public class LecturerController {

    private final LecturerService lecturerService;

    public LecturerController(LecturerService lecturerService) {
        this.lecturerService = lecturerService;
    }

    // ================= LIST =================
    @GetMapping
    public List<Lecturer> getAll() {
        return lecturerService.findAll();
    }

    // ================= READ =================
    @GetMapping("/{id}")
    public Lecturer getById(@PathVariable String id) {
        return lecturerService.findById(id);
    }

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<Lecturer> create(
            @RequestBody CreateLecturerRequest req
    ) {
        return ResponseEntity.ok(lecturerService.create(req));
    }

    // ================= UPDATE =================
    @PutMapping("/{id}")
    public ResponseEntity<Lecturer> update(
            @PathVariable String id,
            @RequestBody UpdateLecturerRequest req
    ) {
        return ResponseEntity.ok(lecturerService.update(id, req));
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        lecturerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
