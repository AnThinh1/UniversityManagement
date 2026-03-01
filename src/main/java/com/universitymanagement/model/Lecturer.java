package com.universitymanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "lecturer")
public class Lecturer {

    @Id
    @Column(name = "lecturer_id", length = 50)
    private String lecturerId;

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
    private String academicRank; // Cử nhân, Thạc sĩ, Tiến sĩ, PGS, GS

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "lecturer")
    private List<ClassSection> classSections;

    @OneToMany(mappedBy = "author")
    private List<Document> documents;

    @OneToOne
    @JoinColumn(name = "user_username")
    private User user; // liên kết user nếu muốn

    public Lecturer() {}
    // getters & setters
}
