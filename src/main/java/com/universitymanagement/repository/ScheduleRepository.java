package com.universitymanagement.repository;

import com.universitymanagement.model.Schedule;
import com.universitymanagement.model.Schedule.DayOfWeek;
import com.universitymanagement.model.ClassSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByClassSection(ClassSection classSection);

    List<Schedule> findByClassSection_IdIn(List<String> classSectionIds);

    List<Schedule> findByDayOfWeek(DayOfWeek dayOfWeek);
}
