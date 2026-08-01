package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import com.vitzemtsov.learningmanagementsystem.service.TeacherService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.ID_PATH;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.TEACHERS;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(TEACHERS)
@RequiredArgsConstructor
@Validated
public class TeacherController {

    private final TeacherService service;

    @PostMapping
    @ResponseStatus(CREATED)
    public TeacherResponse create(@RequestBody @Valid TeacherRequest request) {
        return service.create(request);
    }

    @PutMapping(ID_PATH)
    public TeacherResponse update(@PathVariable @NotNull Long id,
                                  @RequestBody @Valid TeacherRequest request) {
        return service.update(id, request);
    }

    @GetMapping(ID_PATH)
    public TeacherResponse getById(@PathVariable @NotNull Long id) {
        return service.getById(id);
    }

    @GetMapping
    public Page<@NonNull TeacherResponse> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }
}