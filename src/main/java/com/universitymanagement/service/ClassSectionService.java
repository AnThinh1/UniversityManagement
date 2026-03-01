package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateClassSectionRequest;
import com.universitymanagement.dto.request.UpdateClassSectionRequest;
import com.universitymanagement.model.ClassSection;

import java.util.List;

public interface ClassSectionService {

    ClassSection create(CreateClassSectionRequest req);

    ClassSection update(String id, UpdateClassSectionRequest req);

    ClassSection findById(String id);

    List<ClassSection> findAll();
}
