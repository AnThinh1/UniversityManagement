package com.universitymanagement.dto.request;

import java.util.Set;

public class CreateUserRequest {
    public String username;
    public String password;
    public String email;
    public String displayName;

    // STUDENT, LECTURER, STAFF, ADMIN
    public Set<String> roles;
}
