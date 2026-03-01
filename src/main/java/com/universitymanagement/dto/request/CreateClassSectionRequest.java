package com.universitymanagement.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateClassSectionRequest {

    private String id;
    private String courseId;
    private String lecturerId;

    private String semester;
    private String year;

    private Integer minCapacity;
    private Integer maxCapacity;
}
