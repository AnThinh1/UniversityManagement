package com.universitymanagement.service;

import com.universitymanagement.dto.request.StudentSelfUpdateRequest;
import com.universitymanagement.model.Student;

import java.util.List;

public interface StudentService {

    List<Student> findAll();

    Student findById(String studentId);
    Student getCurrentStudent();
    Student updateCurrentStudent(StudentSelfUpdateRequest req);
    Student save(Student student);
    Student update(String id, Student req);
    void deleteById(String studentId);
}
