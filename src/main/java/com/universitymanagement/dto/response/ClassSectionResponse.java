package com.universitymanagement.dto.response;

import com.universitymanagement.model.ClassSection;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassSectionResponse {

    private String id;
    private String semester;
    private String year;

    private Integer minCapacity;
    private Integer maxCapacity;
    private Integer currentStudents;

    private ClassSection.ClassSectionStatus status;

    // lecturer (rút gọn)
    private String lecturerId;
    private String lecturerName;
}
