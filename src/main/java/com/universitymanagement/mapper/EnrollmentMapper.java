package com.universitymanagement.mapper;

import com.universitymanagement.dto.response.ClassSectionResponse;
import com.universitymanagement.dto.response.CourseResponse;
import com.universitymanagement.dto.response.EnrollmentResponse;
import com.universitymanagement.model.*;

public class EnrollmentMapper {

    public static EnrollmentResponse toResponse(Enrollment e) {

        EnrollmentResponse res = new EnrollmentResponse();

        // ================= Enrollment =================
        res.setId(e.getId());
        res.setStatus(e.getStatus());
        res.setType(e.getType());
        res.setRegisteredAt(e.getRegisteredAt());
        res.setSemester(e.getSemester());
        res.setYear(e.getYear());

        // ================= Course =================
        Course c = e.getCourse();
        CourseResponse cr = new CourseResponse();
        cr.setCourseId(c.getCourseId());
        cr.setName(c.getName());
        cr.setType(c.getType());
        cr.setCredit(c.getCredit());

        cr.setMinStudents(c.getMinStudents());
        cr.setMaxStudents(c.getMaxStudents());
        cr.setTotalHours(c.getTotalHours());

        cr.setTheoryLessons(c.getTheoryLessons());
        cr.setPracticeLessons(c.getPracticeLessons());
        cr.setHomeworkLessons(c.getHomeworkLessons());
        cr.setSelfStudyLessons(c.getSelfStudyLessons());
        cr.setGroupDiscussionLessons(c.getGroupDiscussionLessons());

        cr.setStatus(c.getStatus());
        cr.setProgram(c.getProgram());
        cr.setConditions(c.getConditions());

        if (c.getDepartment() != null) {
            cr.setDepartmentId(c.getDepartment().getId());
            cr.setDepartmentName(c.getDepartment().getName());
        }

        res.setCourse(cr);

        // ================= ClassSection =================
        ClassSection cs = e.getClassSection();
        ClassSectionResponse csr = new ClassSectionResponse();
        csr.setId(cs.getId());
        csr.setSemester(cs.getSemester());
        csr.setYear(cs.getYear());

        csr.setMinCapacity(cs.getMinCapacity());
        csr.setMaxCapacity(cs.getMaxCapacity());
        csr.setCurrentStudents(cs.getCurrentStudents());
        csr.setStatus(cs.getStatus());

        if (cs.getLecturer() != null) {
            csr.setLecturerId(cs.getLecturer().getLecturerId());
            csr.setLecturerName(cs.getLecturer().getFullName());
        }

        res.setClassSection(csr);

        return res;
    }
}
