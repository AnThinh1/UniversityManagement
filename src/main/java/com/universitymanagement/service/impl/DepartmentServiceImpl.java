package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateDepartmentRequest;
import com.universitymanagement.dto.request.UpdateDepartmentRequest;
import com.universitymanagement.model.Department;
import com.universitymanagement.repository.DepartmentRepository;
import com.universitymanagement.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findById(String id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found: " + id));
    }

    @Override
    public Department create(CreateDepartmentRequest req) {

        if (departmentRepository.existsById(req.id)) {
            throw new RuntimeException("Department ID already exists");
        }

        Department d = new Department();
        d.setId(req.id);
        d.setName(req.name);
        d.setCode(req.code);
        d.setPhone(req.phone);
        d.setEmail(req.email);
        d.setOfficeAddress(req.officeAddress);
        d.setStatus(req.status);

        return departmentRepository.save(d);
    }

    @Override
    public Department update(String id, UpdateDepartmentRequest req) {

        Department d = findById(id);

        if (req.name != null) d.setName(req.name);
        if (req.phone != null) d.setPhone(req.phone);
        if (req.email != null) d.setEmail(req.email);
        if (req.officeAddress != null) d.setOfficeAddress(req.officeAddress);
        if (req.status != null) d.setStatus(req.status);

        return departmentRepository.save(d);
    }

    @Override
    public void delete(String id) {
        departmentRepository.deleteById(id);
    }
}
