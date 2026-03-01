package com.universitymanagement.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGradeRequest {

    private Long enrollmentId;

    private Double attendanceScore;
    private Double midtermScore;
    private Double finalExamScore;
    private Double practiceScore;
    private Double assignmentScore;
}
