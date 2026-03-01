package com.universitymanagement.model;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "department")
public class Department {

    @Id
    @Column(name = "department_id", length = 50)
    private String id;

    private String name;
    private String code;
    private String phone;
    private String email;
    private String officeAddress;
    private String status;

    @OneToOne
    @JoinColumn(name = "head_of_department_id")
    @JsonIgnore
    private Lecturer headOfDepartment;

    // ❌
    @OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<Major> majors;

    // ❌
    @OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<Course> courses;
}
