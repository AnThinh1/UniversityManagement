package com.universitymanagement.mapper;

import com.universitymanagement.dto.response.GradeResponse;
import com.universitymanagement.model.Grade;

public class GradeMapper {

    public static GradeResponse toResponse(Grade g) {

        GradeResponse res = new GradeResponse();
        res.setId(g.getId());
        res.setScore10(g.getScore10());
        res.setScore4(g.getScore4());
        res.setLetter(g.getLetter().name());
        res.setPassStatus(g.getPassStatus().name());
        res.setGradedAt(g.getGradedAt());

        return res;
    }
}
