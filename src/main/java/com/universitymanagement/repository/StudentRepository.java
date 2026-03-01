package com.universitymanagement.repository;

import com.universitymanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {

    Optional<Student> findByEmail(String email);
    Optional<Student> findByUser_Username(String username);
    boolean existsByEmail(String email);
}
