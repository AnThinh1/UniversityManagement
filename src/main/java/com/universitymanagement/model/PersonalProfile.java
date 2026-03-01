package com.universitymanagement.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "personal_profile")
public class PersonalProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fatherName;
    private String motherName;
    private String fatherJob;
    private String motherJob;
    private String maritalStatus;
    private String birthplace; // nơi sinh
    private String currentAddress;

    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    private Student student;

    public PersonalProfile() {}
    // getters & setters
}
