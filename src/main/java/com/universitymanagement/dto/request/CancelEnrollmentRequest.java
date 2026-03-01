package com.universitymanagement.dto.request;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class CancelEnrollmentRequest {
        private String studentId;
        private String classSectionId;
}


