package com.universitymanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "schedule")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DayOfWeek dayOfWeek;

    public enum DayOfWeek {
        MON, TUE, WED, THU, FRI, SAT, SUN
    }
    private Integer startPeriod;
    private Integer endPeriod;

    private String classroom;
    @ManyToOne
    @JoinColumn(name = "class_section_id")
    private ClassSection classSection;

    public Schedule() {}

}
