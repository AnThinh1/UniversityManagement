package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateUserRequest;
import com.universitymanagement.dto.request.UpdateUserRequest;
import com.universitymanagement.model.User;

import java.util.List;

public interface UserService {

    List<User> findAll();

    User findByUsername(String username);

    User create(CreateUserRequest request);

    User update(String username, UpdateUserRequest request);

    void delete(String username);
    User getCurrentUser();
    User updateCurrentUser(UpdateUserRequest req);
    List<User> findStudentUsers();
    List<User> findLecturerUsers();
}
