package com.universitymanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "document")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code; // mã tài liệu nếu cần
    private String title;
    private String fileUrl;
    private String description;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Lecturer author;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "class_section_id")
    private ClassSection classSection;

    public Document() {}
    // getters & setters
}
