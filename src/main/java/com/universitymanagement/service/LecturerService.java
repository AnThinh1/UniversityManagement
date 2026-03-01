package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateLecturerRequest;
import com.universitymanagement.dto.request.UpdateLecturerRequest;
import com.universitymanagement.model.Lecturer;

import java.util.List;

public interface LecturerService {

    List<Lecturer> findAll();

    Lecturer findById(String lecturerId);

    Lecturer create(CreateLecturerRequest req);

    Lecturer update(String lecturerId, UpdateLecturerRequest req);

    void delete(String lecturerId);
}
