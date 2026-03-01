package com.universitymanagement.controller;

import com.universitymanagement.dto.request.StudentSelfUpdateRequest;
import com.universitymanagement.model.Student;
import com.universitymanagement.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;

    }

    // LIST ALL
    @GetMapping
    public List<Student> getAll() {
        return studentService.findAll();
    }
    // READ ONE
    @GetMapping("/{id}")
    public Student getById(@PathVariable String id) {
        return studentService.findById(id);
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student) {
        return ResponseEntity.ok(studentService.save(student));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(
            @PathVariable String id,
            @RequestBody Student req
    ) {
        return ResponseEntity.ok(studentService.update(id, req));
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // =============================
// STUDENT SELF SERVICE
// =============================

    @GetMapping("/me")
    public Student getMyProfile() {
        return studentService.getCurrentStudent();
    }

    @PutMapping("/me")
    public ResponseEntity<Student> updateMyProfile(
            @RequestBody StudentSelfUpdateRequest req
    ) {
        return ResponseEntity.ok(studentService.updateCurrentStudent(req));
    }
}
