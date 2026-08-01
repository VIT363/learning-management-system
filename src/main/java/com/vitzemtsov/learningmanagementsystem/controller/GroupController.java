package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import com.vitzemtsov.learningmanagementsystem.service.GroupService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.GROUPS;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.GROUPS_STUDENTS;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.ID_PATH;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(GROUPS)
@RequiredArgsConstructor
@Validated
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    @ResponseStatus(CREATED)
    public GroupResponse create(@RequestBody @Valid GroupRequest request) {
        return groupService.create(request);
    }

    @GetMapping(ID_PATH)
    public GroupResponse getById(@PathVariable @NotNull Long id) {
        return groupService.getById(id);
    }

    @GetMapping
    public Page<@NonNull GroupResponse> getAll(Pageable pageable) {
        return groupService.getAll(pageable);
    }

    @PutMapping(ID_PATH)
    public GroupResponse update(@PathVariable @NotNull Long id,
                                @RequestBody @Valid GroupRequest request) {
        return groupService.update(id, request);
    }

    @DeleteMapping(ID_PATH)
    public void delete(@PathVariable @NotNull Long id) {
        groupService.delete(id);
    }

    @PostMapping(GROUPS_STUDENTS)
    public void addStudentToGroup(@PathVariable @NotNull Long groupId,
                                  @PathVariable @NotNull Long studentId) {
        groupService.addStudentToGroup(groupId, studentId);
    }

    @DeleteMapping(GROUPS_STUDENTS)
    public void removeStudentFromGroup(@PathVariable @NotNull Long groupId,
                                       @PathVariable @NotNull Long studentId) {
        groupService.removeStudentFromGroup(groupId, studentId);
    }
}