package com.universitymanagement.dto.request;

import com.universitymanagement.model.Schedule.DayOfWeek;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateScheduleRequest {

    private DayOfWeek dayOfWeek;
    private Integer startPeriod;
    private Integer endPeriod;
    private String classroom;
    private String classSectionId;
}
