package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.service.GroupService;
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
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
@Validated
public class GroupController {

    private final GroupService groupService;
    private final ScheduleService scheduleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroupResponse create(@RequestBody @Valid GroupRequest request) {
        return groupService.create(request);
    }

    @GetMapping("/{id}")
    public GroupResponse getById(@PathVariable @NotNull Long id) {
        return groupService.getById(id);
    }

    @GetMapping
    public Page<@NonNull GroupResponse> getAll(Pageable pageable) {
        return groupService.getAll(pageable);
    }

    @PutMapping("/{id}")
    public GroupResponse update(@PathVariable @NotNull Long id,
                                @RequestBody @Valid GroupRequest request) {
        return groupService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @NotNull Long id) {
        groupService.delete(id);
    }

    @PostMapping("/{groupId}/students/{studentId}")
    public void addStudentToGroup(@PathVariable @NotNull Long groupId,
                                  @PathVariable @NotNull Long studentId) {
        groupService.addStudentToGroup(groupId, studentId);
    }

    @DeleteMapping("/{groupId}/students/{studentId}")
    public void removeStudentFromGroup(@PathVariable @NotNull Long groupId,
                                       @PathVariable @NotNull Long studentId) {
        groupService.removeStudentFromGroup(groupId, studentId);
    }

    @GetMapping("/{groupId}/schedules")
    public Page<@NonNull ScheduleResponse> getSchedulesByGroup(@PathVariable @NotNull Long groupId,
                                                               Pageable pageable) {
        return scheduleService.getByGroupId(groupId, pageable);
    }
}
