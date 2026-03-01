package com.universitymanagement.repository;

import com.universitymanagement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, String> {

    boolean existsByCode(String code);
}
