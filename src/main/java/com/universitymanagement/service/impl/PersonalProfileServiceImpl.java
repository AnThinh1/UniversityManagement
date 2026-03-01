package com.universitymanagement.service.impl;

import com.universitymanagement.model.PersonalProfile;
import com.universitymanagement.model.Student;
import com.universitymanagement.repository.PersonalProfileRepository;
import com.universitymanagement.repository.StudentRepository;
import com.universitymanagement.service.PersonalProfileService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonalProfileServiceImpl implements PersonalProfileService {

    private final PersonalProfileRepository profileRepo;
    private final StudentRepository studentRepo;

    public PersonalProfileServiceImpl(
            PersonalProfileRepository profileRepo,
            StudentRepository studentRepo
    ) {
        this.profileRepo = profileRepo;
        this.studentRepo = studentRepo;
    }

    @Override
    public List<PersonalProfile> findAll() {
        return profileRepo.findAll();
    }

    @Override
    public PersonalProfile findById(Long id) {
        return profileRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @Override
    public PersonalProfile findByStudentId(String studentId) {
        return profileRepo.findByStudent_StudentId(studentId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @Override
    public PersonalProfile create(String studentId, PersonalProfile profile) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (profileRepo.existsByStudent_StudentId(studentId)) {
            throw new RuntimeException("Student already has profile");
        }

        profile.setStudent(student);

        return profileRepo.save(profile);
    }

    @Override
    public PersonalProfile update(Long id, PersonalProfile req) {

        PersonalProfile db = findById(id);

        if (req.getFatherName() != null)
            db.setFatherName(req.getFatherName());

        if (req.getMotherName() != null)
            db.setMotherName(req.getMotherName());

        if (req.getFatherJob() != null)
            db.setFatherJob(req.getFatherJob());

        if (req.getMotherJob() != null)
            db.setMotherJob(req.getMotherJob());

        if (req.getMaritalStatus() != null)
            db.setMaritalStatus(req.getMaritalStatus());

        if (req.getBirthplace() != null)
            db.setBirthplace(req.getBirthplace());

        if (req.getCurrentAddress() != null)
            db.setCurrentAddress(req.getCurrentAddress());

        return profileRepo.save(db);
    }

    @Override
    public void delete(Long id) {

        PersonalProfile profile = findById(id);

        Student student = profile.getStudent();

        if (student != null) {
            student.setPersonalProfile(null);
        }

        profileRepo.delete(profile);
    }
}