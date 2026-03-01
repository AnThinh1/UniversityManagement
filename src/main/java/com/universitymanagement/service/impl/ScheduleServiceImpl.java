package com.universitymanagement.service.impl;

import com.universitymanagement.dto.request.CreateScheduleRequest;
import com.universitymanagement.model.ClassSection;
import com.universitymanagement.model.Schedule;
import com.universitymanagement.model.Student;
import com.universitymanagement.repository.ClassSectionRepository;
import com.universitymanagement.repository.ScheduleRepository;
import com.universitymanagement.repository.StudentRepository;
import com.universitymanagement.service.ScheduleService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepo;
    private final ClassSectionRepository classSectionRepo;
    private final StudentRepository studentRepository;

    public ScheduleServiceImpl(
            ScheduleRepository scheduleRepo,
            ClassSectionRepository classSectionRepo,
            StudentRepository studentRepository
    ) {
        this.scheduleRepo = scheduleRepo;
        this.classSectionRepo = classSectionRepo;
        this.studentRepository = studentRepository;
    }

    @Override
    public Schedule create(CreateScheduleRequest req) {

        ClassSection section = classSectionRepo.findById(req.getClassSectionId())
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));

        // ✅ Check trùng lịch TRONG CÙNG CLASS SECTION
        List<Schedule> existing = scheduleRepo.findByClassSection(section);

        for (Schedule s : existing) {
            if (s.getDayOfWeek() == req.getDayOfWeek()
                    && isOverlap(
                    s.getStartPeriod(), s.getEndPeriod(),
                    req.getStartPeriod(), req.getEndPeriod()
            )) {
                throw new RuntimeException("Schedule overlaps with existing schedule");
            }
        }

        Schedule schedule = new Schedule();
        schedule.setDayOfWeek(req.getDayOfWeek());
        schedule.setStartPeriod(req.getStartPeriod());
        schedule.setEndPeriod(req.getEndPeriod());
        schedule.setClassroom(req.getClassroom());
        schedule.setClassSection(section);

        return scheduleRepo.save(schedule);
    }

    @Override
    public List<Schedule> getByClassSection(String classSectionId) {

        ClassSection section = classSectionRepo.findById(classSectionId)
                .orElseThrow(() -> new RuntimeException("ClassSection not found"));

        return scheduleRepo.findByClassSection(section);
    }

    private boolean isOverlap(
            Integer start1, Integer end1,
            Integer start2, Integer end2
    ) {
        return start1 <= end2 && start2 <= end1;
    }
    @Override
    public List<Schedule> getMySchedule() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        Student student = studentRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<String> classSectionIds = student.getEnrollments()
                .stream()
                .map(e -> e.getClassSection().getId())
                .toList();

        return scheduleRepo.findByClassSection_IdIn(classSectionIds);
    }
}
