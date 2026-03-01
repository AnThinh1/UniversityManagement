package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateLecturerRequest;
import com.universitymanagement.dto.request.UpdateLecturerRequest;
import com.universitymanagement.model.Department;
import com.universitymanagement.model.Lecturer;
import com.universitymanagement.model.User;
import com.universitymanagement.repository.DepartmentRepository;
import com.universitymanagement.repository.LecturerRepository;
import com.universitymanagement.repository.UserRepository;
import com.universitymanagement.service.LecturerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LecturerServiceImpl implements LecturerService {
    private final LecturerRepository lecturerRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;


    public LecturerServiceImpl(
            LecturerRepository lecturerRepository,
            DepartmentRepository departmentRepository,
            UserRepository userRepository
    ) {
        this.lecturerRepository = lecturerRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
    }


    // ================= READ =================

    @Override
    public List<Lecturer> findAll() {
        return lecturerRepository.findAll();
    }

    @Override
    public Lecturer findById(String lecturerId) {
        return lecturerRepository.findById(lecturerId)
                .orElseThrow(() -> new RuntimeException("Lecturer not found: " + lecturerId));
    }

    // ================= CREATE =================

    @Override
    public Lecturer create(CreateLecturerRequest req) {

        if (lecturerRepository.existsById(req.lecturerId)) {
            throw new RuntimeException("Lecturer ID already exists");
        }

        if (lecturerRepository.existsByEmail(req.email)) {
            throw new RuntimeException("Email already exists");
        }

        Lecturer l = new Lecturer();
        l.setLecturerId(req.lecturerId);
        l.setEmail(req.email);
        l.setFullName(req.fullName);
        l.setDob(req.dob);
        l.setPhone(req.phone);
        l.setGender(req.gender);
        l.setNationality(req.nationality);
        l.setEthnicity(req.ethnicity);
        l.setReligion(req.religion);
        l.setIdCard(req.idCard);
        l.setIdCardDate(req.idCardDate);
        l.setIdCardPlace(req.idCardPlace);
        l.setHometown(req.hometown);
        l.setPermanentAddress(req.permanentAddress);
        l.setAcademicRank(req.academicRank);

        if (req.departmentId != null) {
            Department dept = departmentRepository.findById(req.departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found: " + req.departmentId));
            l.setDepartment(dept);
        }

        // ================== GÁN USER ==================
        if (req.userUsername != null) {

            User user = userRepository.findById(req.userUsername)
                    .orElseThrow(() -> new RuntimeException("User not found: " + req.userUsername));

            if (!user.hasRole("LECTURER")) {
                throw new RuntimeException("User does not have LECTURER role");
            }

            l.setUser(user);
        }

        // ⚠️ RETURN PHẢI Ở CUỐI
        return lecturerRepository.save(l);
    }

    // ================= UPDATE =================

    @Override
    public Lecturer update(String lecturerId, UpdateLecturerRequest req) {

        Lecturer l = findById(lecturerId);

        if (req.email != null) l.setEmail(req.email);
        if (req.fullName != null) l.setFullName(req.fullName);
        if (req.dob != null) l.setDob(req.dob);
        if (req.phone != null) l.setPhone(req.phone);
        if (req.gender != null) l.setGender(req.gender);
        if (req.nationality != null) l.setNationality(req.nationality);
        if (req.ethnicity != null) l.setEthnicity(req.ethnicity);
        if (req.religion != null) l.setReligion(req.religion);
        if (req.idCard != null) l.setIdCard(req.idCard);
        if (req.idCardDate != null) l.setIdCardDate(req.idCardDate);
        if (req.idCardPlace != null) l.setIdCardPlace(req.idCardPlace);
        if (req.hometown != null) l.setHometown(req.hometown);
        if (req.permanentAddress != null) l.setPermanentAddress(req.permanentAddress);
        if (req.academicRank != null) l.setAcademicRank(req.academicRank);

        if (req.departmentId != null) {
            Department dept = departmentRepository.findById(req.departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found: " + req.departmentId));
            l.setDepartment(dept);
        }

        return lecturerRepository.save(l);
    }

    // ================= DELETE =================

    @Override
    public void delete(String lecturerId) {
        lecturerRepository.deleteById(lecturerId);
    }
}
