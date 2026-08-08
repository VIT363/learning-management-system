package com.vitzemtsov.learningmanagementsystem.service;

import com.vitzemtsov.learningmanagementsystem.dto.request.CourseRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.CourseResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CourseService {

    CourseResponse create(CourseRequest request);

    CourseResponse getById(Long id);

    Page<@NonNull CourseResponse> getAll(Pageable pageable);

    CourseResponse update(Long id, CourseRequest request);

    void delete(Long id);
}