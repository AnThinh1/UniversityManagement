package com.universitymanagement.dto.response;

import com.universitymanagement.model.Enrollment;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

//@Getter
//@Setter
//public class EnrollmentResponse {
//
//    private Long id;
//
//    // course
//    private String courseId;
//    private String courseName;
//
//    // class section
//    private String classSectionId;
//    private String semester;
//    private String year;
//
//    // enrollment
//    private Enrollment.EnrollmentType type;
//    private Enrollment.EnrollmentStatus status;
//    private LocalDateTime registeredAt; // ✅ THÊM DÒNG NÀY
//}

@Getter
@Setter
public class EnrollmentResponse {

    private Long id;
    private Enrollment.EnrollmentStatus status;
    private Enrollment.EnrollmentType type;
    private LocalDateTime registeredAt;

    private String semester;
    private String year;

    private CourseResponse course;
    private ClassSectionResponse classSection;
}

