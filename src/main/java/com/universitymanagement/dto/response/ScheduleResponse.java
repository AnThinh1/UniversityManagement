package com.universitymanagement.dto.response;

import com.universitymanagement.model.Schedule.DayOfWeek;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScheduleResponse {

    private Long id;
    private DayOfWeek dayOfWeek;
    private Integer startPeriod;
    private Integer endPeriod;
    private String classroom;
    private String classSectionId;
}
