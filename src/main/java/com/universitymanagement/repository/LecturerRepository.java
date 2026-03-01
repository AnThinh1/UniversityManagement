package com.universitymanagement.repository;

import com.universitymanagement.model.Lecturer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LecturerRepository extends JpaRepository<Lecturer, String> {

    Optional<Lecturer> findByEmail(String email);

    boolean existsByEmail(String email);
}
