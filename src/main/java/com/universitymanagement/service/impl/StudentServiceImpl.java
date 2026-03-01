package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.StudentSelfUpdateRequest;
import com.universitymanagement.model.Gender;
import com.universitymanagement.model.Major;
import com.universitymanagement.model.Student;
import com.universitymanagement.repository.MajorRepository;
import com.universitymanagement.repository.StudentRepository;
import com.universitymanagement.repository.UserRepository;
import com.universitymanagement.service.StudentService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final MajorRepository majorRepository;

    public StudentServiceImpl(StudentRepository studentRepository,
    MajorRepository majorRepository, UserRepository userRepository) {
        this.studentRepository = studentRepository;
        this.majorRepository = majorRepository;
        this.userRepository = userRepository;
    }


    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(String studentId) {
        return studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found: " + studentId)
                );
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteById(String studentId) {
        studentRepository.deleteById(studentId);
    }
    @Override
    public Student update(String id, Student req) {

        Student db = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));

        // Basic info
        if (req.getEmail() != null)
            db.setEmail(req.getEmail());

        if (req.getFullName() != null)
            db.setFullName(req.getFullName());

        if (req.getDob() != null)
            db.setDob(req.getDob());

        if (req.getPhone() != null)
            db.setPhone(req.getPhone());

        if (req.getGender() != null)
            db.setGender(req.getGender());

        // Identity info
        if (req.getNationality() != null)
            db.setNationality(req.getNationality());

        if (req.getEthnicity() != null)
            db.setEthnicity(req.getEthnicity());

        if (req.getReligion() != null)
            db.setReligion(req.getReligion());

        if (req.getIdCard() != null)
            db.setIdCard(req.getIdCard());

        if (req.getIdCardDate() != null)
            db.setIdCardDate(req.getIdCardDate());

        if (req.getIdCardPlace() != null)
            db.setIdCardPlace(req.getIdCardPlace());

        // Address info
        if (req.getHometown() != null)
            db.setHometown(req.getHometown());

        if (req.getPermanentAddress() != null)
            db.setPermanentAddress(req.getPermanentAddress());

        // Academic info
        if (req.getStatus() != null)
            db.setStatus(req.getStatus());

        if (req.getCohort() != null)
            db.setCohort(req.getCohort());

        if (req.getMajor() != null && req.getMajor().getId() != null) {
            Major major = majorRepository.findById(req.getMajor().getId())
                    .orElseThrow(() -> new RuntimeException("Major not found"));
            db.setMajor(major);
        }

        if (req.getUser() != null)
            db.setUser(req.getUser());

        return studentRepository.save(db);
    }

    @Override
    public Student getCurrentStudent() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        return studentRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));
    }

    @Override
    public Student updateCurrentStudent(StudentSelfUpdateRequest req) {

        Student student = getCurrentStudent();

        if (req.getPhone() != null)
            student.setPhone(req.getPhone());

        if (req.getPermanentAddress() != null)
            student.setPermanentAddress(req.getPermanentAddress());

        if (req.getEmail() != null)
            student.setEmail(req.getEmail());

        if (req.getNationality() != null)
            student.setNationality(req.getNationality());

        if (req.getEthnicity() != null)
            student.setEthnicity(req.getEthnicity());

        if (req.getReligion() != null)
            student.setReligion(req.getReligion());

        if (req.getIdCard() != null)
            student.setIdCard(req.getIdCard());

        if (req.getIdCardDate() != null)
            student.setIdCardDate(req.getIdCardDate());

        if (req.getIdCardPlace() != null)
            student.setIdCardPlace(req.getIdCardPlace());

        if (req.getGender() != null)
            student.setGender(Gender.valueOf(req.getGender()));

        return studentRepository.save(student);
    }

}
