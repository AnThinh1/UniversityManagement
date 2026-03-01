package com.universitymanagement.dto.response;

import com.universitymanagement.model.Grade.GradeLetter;
import com.universitymanagement.model.Grade.PassStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GradeResponse {

    private Long id;

    private Double score10;
    private Double score4;
    private String letter;
    private String passStatus;

    private LocalDateTime gradedAt;
}
