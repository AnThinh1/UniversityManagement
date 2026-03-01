package com.universitymanagement.dto.request;

import com.universitymanagement.model.ClassSection.ClassSectionStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateClassSectionRequest {

    private Integer minCapacity;
    private Integer maxCapacity;
    private ClassSectionStatus status;
}
