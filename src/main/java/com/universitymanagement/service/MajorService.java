package com.universitymanagement.service;

import com.universitymanagement.model.Major;

import java.util.List;

public interface MajorService {

    List<Major> findAll();

    Major findById(String id);

    Major create(Major major);

    Major update(String id, Major req);

    void delete(String id);
}