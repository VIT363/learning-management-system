package com.vitzemtsov.learningmanagementsystem.controller;

import com.vitzemtsov.learningmanagementsystem.dto.request.CourseRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.CourseResponse;
import com.vitzemtsov.learningmanagementsystem.service.CourseService;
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
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
@Validated
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@RequestBody @Valid CourseRequest request) {
        return courseService.create(request);
    }

    @GetMapping("/{id}")
    public CourseResponse getById(@PathVariable @NotNull Long id) {
        return courseService.getById(id);
    }

    @GetMapping
    public Page<@NonNull CourseResponse> getAll(Pageable pageable) {
        return courseService.getAll(pageable);
    }

    @PutMapping("/{id}")
    public CourseResponse update(@PathVariable @NotNull Long id, @RequestBody @Valid CourseRequest request) {
        return courseService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @NotNull Long id) {
        courseService.delete(id);
    }
}
