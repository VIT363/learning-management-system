package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import com.vitzemtsov.learningmanagementsystem.service.ScheduleService;
import com.vitzemtsov.learningmanagementsystem.service.TeacherService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
@Validated
public class TeacherController {

    private final ScheduleService scheduleService;
    private final TeacherService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherResponse create(@RequestBody @Valid TeacherRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public TeacherResponse update(@PathVariable @NotNull Long id,
                                  @RequestBody @Valid TeacherRequest request) {
        return service.update(id, request);
    }

    @GetMapping("/{id}")
    public TeacherResponse getById(@PathVariable @NotNull Long id) {
        return service.getById(id);
    }

    @GetMapping
    public Page<@NonNull TeacherResponse> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{teacherId}/schedules")
    public Page<@NonNull ScheduleResponse> getSchedulesByTeacher(
            @PathVariable Long teacherId, Pageable pageable) {
        return scheduleService.getByTeacherId(teacherId, pageable);
    }
}
