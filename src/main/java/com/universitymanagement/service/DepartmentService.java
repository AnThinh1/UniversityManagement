package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateDepartmentRequest;
import com.universitymanagement.dto.request.UpdateDepartmentRequest;
import com.universitymanagement.model.Department;

import java.util.List;

public interface DepartmentService {

    List<Department> findAll();

    Department findById(String id);

    Department create(CreateDepartmentRequest req);

    Department update(String id, UpdateDepartmentRequest req);

    void delete(String id);
}
