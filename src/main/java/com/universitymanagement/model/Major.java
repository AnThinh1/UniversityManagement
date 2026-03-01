package com.universitymanagement.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "major")
public class Major {

    @Id
    @Column(name = "major_id", length = 50)
    private String id;

    private String name;
    private String code;
    private Integer trainingDuration;
    private String degreeLevel;
    private Integer requiredCredits;
    private String status;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department; // ✅ OK

    // ❌
    @OneToMany(mappedBy = "major")
    @JsonIgnore
    private List<Student> students;
}
