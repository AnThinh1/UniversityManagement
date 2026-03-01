package com.universitymanagement.repository;

import com.universitymanagement.model.PersonalProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonalProfileRepository extends JpaRepository<PersonalProfile, Long> {

    Optional<PersonalProfile> findByStudent_StudentId(String studentId);

    boolean existsByStudent_StudentId(String studentId);
}