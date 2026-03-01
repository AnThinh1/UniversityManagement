package com.universitymanagement.service;

import com.universitymanagement.dto.request.CreateScheduleRequest;
import com.universitymanagement.model.Schedule;

import java.util.List;

public interface ScheduleService {

    Schedule create(CreateScheduleRequest req);
    List<Schedule> getByClassSection(String classSectionId);
    List<Schedule> getMySchedule();
}
