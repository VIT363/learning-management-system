package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.ScheduleRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.service.ScheduleService;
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
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
@Validated
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleResponse create(@RequestBody @Valid ScheduleRequest request) {
        return scheduleService.create(request);
    }

    @PutMapping("/{id}")
    public ScheduleResponse update(@PathVariable @NotNull Long id,
                                   @RequestBody @Valid ScheduleRequest request) {
        return scheduleService.update(id, request);
    }

    @GetMapping("{id}")
    public ScheduleResponse getById(@PathVariable @NotNull Long id) {
        return scheduleService.getById(id);
    }

    @GetMapping
    public Page<@NonNull ScheduleResponse> getAll(Pageable pageable) {
        return scheduleService.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @NotNull Long id) {
        scheduleService.delete(id);
    }
}
