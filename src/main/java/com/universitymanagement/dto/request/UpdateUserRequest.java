package com.universitymanagement.dto.request;

import java.util.Set;

public class UpdateUserRequest {
    public String password;
    public String email;
    public String displayName;
    public Set<String> roles; // optional
}
