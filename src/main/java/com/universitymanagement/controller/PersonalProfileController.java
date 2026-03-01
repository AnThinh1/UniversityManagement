package com.universitymanagement.controller;

import com.universitymanagement.model.PersonalProfile;
import com.universitymanagement.service.PersonalProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personal-profiles")
public class PersonalProfileController {

    private final PersonalProfileService service;

    public PersonalProfileController(PersonalProfileService service) {
        this.service = service;
    }

    // ===== GET ALL =====
    @GetMapping
    public List<PersonalProfile> getAll() {
        return service.findAll();
    }

    // ===== GET BY ID =====
    @GetMapping("/{id}")
    public PersonalProfile getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // ===== GET BY STUDENT =====
    @GetMapping("/student/{studentId}")
    public PersonalProfile getByStudent(@PathVariable String studentId) {
        return service.findByStudentId(studentId);
    }

    // ===== CREATE =====
    @PostMapping("/student/{studentId}")
    public ResponseEntity<PersonalProfile> create(
            @PathVariable String studentId,
            @RequestBody PersonalProfile profile
    ) {
        return ResponseEntity.ok(service.create(studentId, profile));
    }

    // ===== UPDATE =====
    @PutMapping("/{id}")
    public ResponseEntity<PersonalProfile> update(
            @PathVariable Long id,
            @RequestBody PersonalProfile req
    ) {
        return ResponseEntity.ok(service.update(id, req));
    }

    // ===== DELETE =====
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}