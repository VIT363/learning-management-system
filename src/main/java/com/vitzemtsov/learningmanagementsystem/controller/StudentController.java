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
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@Validated
public class StudentController {

    private final StudentService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    StudentResponse create(@RequestBody @Valid StudentRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    StudentResponse update(@PathVariable @NotNull Long id,
                           @RequestBody @Valid StudentRequest request) {
        return service.update(id, request);
    }

    @GetMapping("/{id}")
    StudentResponse getById(@PathVariable @NotNull Long id) {
        return service.getById(id);
    }

    @GetMapping
    Page<@NonNull StudentResponse> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @NotNull Long id) {
        service.delete(id);
    }
}
