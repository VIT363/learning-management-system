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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.ID_PATH;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.SCHEDULES;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(SCHEDULES)
@RequiredArgsConstructor
@Validated
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    @ResponseStatus(CREATED)
    public ScheduleResponse create(@RequestBody @Valid ScheduleRequest request) {
        return scheduleService.create(request);
    }

    @PutMapping(ID_PATH)
    public ScheduleResponse update(@PathVariable @NotNull Long id,
                                   @RequestBody @Valid ScheduleRequest request) {
        return scheduleService.update(id, request);
    }

    @GetMapping(ID_PATH)
    public ScheduleResponse getById(@PathVariable @NotNull Long id) {
        return scheduleService.getById(id);
    }

    @DeleteMapping(ID_PATH)
    public void delete(@PathVariable @NotNull Long id) {
        scheduleService.delete(id);
    }

    @GetMapping
    public Page<@NonNull ScheduleResponse> getSchedules(
            @RequestParam(required = false) Long groupId,
            @RequestParam(required = false) Long teacherId,
            Pageable pageable) {
        return scheduleService.getSchedules(groupId, teacherId, pageable);
    }
}