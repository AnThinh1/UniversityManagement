package com.universitymanagement.repository;

import com.universitymanagement.model.ClassSection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassSectionRepository extends JpaRepository<ClassSection, String> {
}
