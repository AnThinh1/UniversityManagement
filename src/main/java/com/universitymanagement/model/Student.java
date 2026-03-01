package com.universitymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "student_id", length = 50)
    private String studentId;

    @Column(nullable = false, unique = true)
    private String email;

    private String fullName;
    private LocalDate dob;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String nationality;
    private String ethnicity;
    private String religion;

    private String idCard;
    private LocalDate idCardDate;
    private String idCardPlace;

    private String hometown;
    private String permanentAddress;

    private String status;
    private String cohort;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    @OneToOne
    @JoinColumn(name = "user_username")
//    @JsonIgnore
    private User user;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    @JsonIgnore
    private PersonalProfile personalProfile;

    @OneToMany(mappedBy = "student")
    @JsonIgnore
    private List<Enrollment> enrollments;

    @OneToMany(mappedBy = "student")
    @JsonIgnore
    private List<Grade> grades;

    @OneToMany(mappedBy = "student")
    @JsonIgnore
    private List<LearningHistory> histories;
}
