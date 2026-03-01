package com.universitymanagement.mapper;

import com.universitymanagement.dto.response.ScheduleResponse;
import com.universitymanagement.model.Schedule;

public class ScheduleMapper {

    public static ScheduleResponse toResponse(Schedule s) {

        ScheduleResponse res = new ScheduleResponse();
        res.setId(s.getId());
        res.setDayOfWeek(s.getDayOfWeek());
        res.setStartPeriod(s.getStartPeriod());
        res.setEndPeriod(s.getEndPeriod());
        res.setClassroom(s.getClassroom());
        res.setClassSectionId(s.getClassSection().getId());
        return res;
    }
}
