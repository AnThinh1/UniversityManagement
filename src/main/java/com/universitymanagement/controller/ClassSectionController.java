package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateClassSectionRequest;
import com.universitymanagement.dto.request.UpdateClassSectionRequest;
import com.universitymanagement.model.ClassSection;
import com.universitymanagement.service.ClassSectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/class-sections")
public class ClassSectionController {

    private final ClassSectionService classSectionService;

    public ClassSectionController(ClassSectionService classSectionService) {
        this.classSectionService = classSectionService;
    }

    // ADMIN + STAFF
    @PostMapping
    public ResponseEntity<ClassSection> create(
            @RequestBody CreateClassSectionRequest req
    ) {
        return ResponseEntity.ok(classSectionService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassSection> update(
            @PathVariable String id,
            @RequestBody UpdateClassSectionRequest req
    ) {
        return ResponseEntity.ok(classSectionService.update(id, req));
    }

    @GetMapping
    public List<ClassSection> getAll() {
        return classSectionService.findAll();
    }

    @GetMapping("/{id}")
    public ClassSection getById(@PathVariable String id) {
        return classSectionService.findById(id);
    }
}
