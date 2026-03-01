package com.universitymanagement.controller;

import com.universitymanagement.model.Major;
import com.universitymanagement.service.MajorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/majors")
public class MajorController {

    private final MajorService majorService;

    public MajorController(MajorService majorService) {
        this.majorService = majorService;
    }

    // ===== GET ALL =====
    @GetMapping
    public List<Major> getAll() {
        return majorService.findAll();
    }

    // ===== GET ONE =====
    @GetMapping("/{id}")
    public Major getById(@PathVariable String id) {
        return majorService.findById(id);
    }

    // ===== CREATE =====
    @PostMapping
    public ResponseEntity<Major> create(@RequestBody Major major) {
        return ResponseEntity.ok(majorService.create(major));
    }

    // ===== UPDATE =====
    @PutMapping("/{id}")
    public ResponseEntity<Major> update(
            @PathVariable String id,
            @RequestBody Major req
    ) {
        return ResponseEntity.ok(majorService.update(id, req));
    }

    // ===== DELETE =====
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        majorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}