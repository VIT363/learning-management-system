package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.StudentRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.StudentResponse;
import com.vitzemtsov.learningmanagementsystem.service.StudentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.ID_PATH;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.STUDENTS;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(STUDENTS)
@RequiredArgsConstructor
@Validated
public class StudentController {

    private final StudentService service;

    @PostMapping
    @ResponseStatus(CREATED)
    public StudentResponse create(@RequestBody @Valid StudentRequest request) {
        return service.create(request);
    }

    @PutMapping(ID_PATH)
    public StudentResponse update(@PathVariable @NotNull Long id,
                                  @RequestBody @Valid StudentRequest request) {
        return service.update(id, request);
    }

    @GetMapping(ID_PATH)
    public StudentResponse getById(@PathVariable @NotNull Long id) {
        return service.getById(id);
    }

    @GetMapping
    public Page<@NonNull StudentResponse> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    @DeleteMapping(ID_PATH)
    public void delete(@PathVariable @NotNull Long id) {
        service.delete(id);
    }
}