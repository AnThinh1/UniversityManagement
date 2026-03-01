package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateGradeRequest;
import com.universitymanagement.model.Grade;

public interface GradeService {

    Grade createGrade(CreateGradeRequest req);
}
