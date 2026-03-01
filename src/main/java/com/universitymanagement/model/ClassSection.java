package com.universitymanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "class_section")
public class ClassSection {

    @Id
    @Column(name = "class_section_id", length = 50)
    private String id;

    private String semester;
    private String year;

    private Integer minCapacity;
    private Integer maxCapacity;
    private Integer currentStudents;

    @ManyToOne
    @JoinColumn(name = "lecturer_id")
    private Lecturer lecturer;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "classSection")
    @JsonIgnore
    private List<Enrollment> enrollments;

    @OneToMany(mappedBy = "classSection")
    @JsonIgnore
    private List<Document> documents;

    @OneToMany(mappedBy = "classSection")
    @JsonIgnore
    private List<Schedule> schedules;

    @Enumerated(EnumType.STRING)
    private ClassSectionStatus status;

    public enum ClassSectionStatus {
        OPEN,
        CLOSED,
        CANCELLED
    }
}
