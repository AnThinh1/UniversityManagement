package com.universitymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "roles")
public class Role {
    @Id
    @Column(name = "role_name", length = 50)
    private String name; // e.g., ROLE_ADMIN, ROLE_STAFF, ROLE_LECTURER, ROLE_STUDENT

    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<User> users = new HashSet<>();

    public Role() {}
    public Role(RoleName roleName) { this.name = roleName.name(); }

    // getters & setters
}
