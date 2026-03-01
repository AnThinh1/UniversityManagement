package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateDepartmentRequest;
import com.universitymanagement.dto.request.UpdateDepartmentRequest;
import com.universitymanagement.model.Department;
import com.universitymanagement.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // LIST
    @GetMapping
    public List<Department> getAll() {
        return departmentService.findAll();
    }

    // READ
    @GetMapping("/{id}")
    public Department getById(@PathVariable String id) {
        return departmentService.findById(id);
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Department> create(
            @RequestBody CreateDepartmentRequest req
    ) {
        return ResponseEntity.ok(departmentService.create(req));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Department> update(
            @PathVariable String id,
            @RequestBody UpdateDepartmentRequest req
    ) {
        return ResponseEntity.ok(departmentService.update(id, req));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        departmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
