package com.universitymanagement.service;

import com.universitymanagement.model.PersonalProfile;

import java.util.List;

public interface PersonalProfileService {

    List<PersonalProfile> findAll();

    PersonalProfile findById(Long id);

    PersonalProfile findByStudentId(String studentId);

    PersonalProfile create(String studentId, PersonalProfile profile);

    PersonalProfile update(Long id, PersonalProfile req);

    void delete(Long id);
}