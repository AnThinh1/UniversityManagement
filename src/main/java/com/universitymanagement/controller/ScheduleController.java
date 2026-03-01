package com.universitymanagement.controller;

import com.universitymanagement.dto.request.CreateScheduleRequest;
import com.universitymanagement.dto.response.ScheduleResponse;
import com.universitymanagement.mapper.ScheduleMapper;
import com.universitymanagement.model.Schedule;
import com.universitymanagement.service.ScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    // ================= ADMIN / STAFF =================
    @PostMapping
    public ResponseEntity<ScheduleResponse> create(
            @RequestBody CreateScheduleRequest req
    ) {
        Schedule s = scheduleService.create(req);
        return ResponseEntity.ok(ScheduleMapper.toResponse(s));
    }

    // ================= VIEW =================
    @GetMapping("/class-section/{id}")
    public List<ScheduleResponse> getByClassSection(@PathVariable String id) {
        return scheduleService.getByClassSection(id)
                .stream()
                .map(ScheduleMapper::toResponse)
                .toList();
    }
    @GetMapping("/me")
    public List<ScheduleResponse> getMySchedule() {
        return scheduleService.getMySchedule()
                .stream()
                .map(ScheduleMapper::toResponse)
                .toList();
    }
}
