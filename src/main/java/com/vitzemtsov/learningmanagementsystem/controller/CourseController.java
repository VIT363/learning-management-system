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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.COURSES;
import static com.vitzemtsov.learningmanagementsystem.constants.ApiPaths.ID_PATH;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping(COURSES)
@RequiredArgsConstructor
@Validated
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @ResponseStatus(CREATED)
    public CourseResponse create(@RequestBody @Valid CourseRequest request) {
        return courseService.create(request);
    }

    @GetMapping(ID_PATH)
    public CourseResponse getById(@PathVariable @NotNull Long id) {
        return courseService.getById(id);
    }

    @GetMapping
    public Page<@NonNull CourseResponse> getAll(Pageable pageable) {
        return courseService.getAll(pageable);
    }

    @PutMapping(ID_PATH)
    public CourseResponse update(@PathVariable @NotNull Long id, @RequestBody @Valid CourseRequest request) {
        return courseService.update(id, request);
    }

    @DeleteMapping(ID_PATH)
    public void delete(@PathVariable @NotNull Long id) {
        courseService.delete(id);
    }
}