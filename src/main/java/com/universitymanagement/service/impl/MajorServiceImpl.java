package com.universitymanagement.service.impl;

import com.universitymanagement.model.Department;
import com.universitymanagement.model.Major;
import com.universitymanagement.repository.DepartmentRepository;
import com.universitymanagement.repository.MajorRepository;
import com.universitymanagement.service.MajorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorServiceImpl implements MajorService {

    private final MajorRepository majorRepo;
    private final DepartmentRepository departmentRepo;

    public MajorServiceImpl(
            MajorRepository majorRepo,
            DepartmentRepository departmentRepo
    ) {
        this.majorRepo = majorRepo;
        this.departmentRepo = departmentRepo;
    }

    @Override
    public List<Major> findAll() {
        return majorRepo.findAll();
    }

    @Override
    public Major findById(String id) {
        return majorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Major not found: " + id));
    }

    @Override
    public Major create(Major major) {

        if (majorRepo.existsById(major.getId())) {
            throw new RuntimeException("Major already exists");
        }

        if (major.getDepartment() != null &&
                major.getDepartment().getId() != null) {

            Department dept = departmentRepo.findById(
                    major.getDepartment().getId()
            ).orElseThrow(() -> new RuntimeException("Department not found"));

            major.setDepartment(dept);
        }

        return majorRepo.save(major);
    }

    @Override
    public Major update(String id, Major req) {

        Major db = findById(id);

        if (req.getName() != null)
            db.setName(req.getName());

        if (req.getCode() != null)
            db.setCode(req.getCode());

        if (req.getTrainingDuration() != null)
            db.setTrainingDuration(req.getTrainingDuration());

        if (req.getDegreeLevel() != null)
            db.setDegreeLevel(req.getDegreeLevel());

        if (req.getRequiredCredits() != null)
            db.setRequiredCredits(req.getRequiredCredits());

        if (req.getStatus() != null)
            db.setStatus(req.getStatus());

        if (req.getDepartment() != null &&
                req.getDepartment().getId() != null) {

            Department dept = departmentRepo.findById(
                    req.getDepartment().getId()
            ).orElseThrow(() -> new RuntimeException("Department not found"));

            db.setDepartment(dept);
        }

        return majorRepo.save(db);
    }

    @Override
    public void delete(String id) {

        Major major = findById(id);

        if (major.getStudents() != null && !major.getStudents().isEmpty()) {
            throw new RuntimeException("Cannot delete major with students");
        }

        majorRepo.delete(major);
    }
}