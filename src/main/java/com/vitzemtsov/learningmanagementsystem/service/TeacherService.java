package com.vitzemtsov.learningmanagementsystem.service;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TeacherService {

    TeacherResponse create(TeacherRequest request);

    TeacherResponse update(Long id, TeacherRequest request);

    TeacherResponse getById(Long id);

    Page<@NonNull TeacherResponse> getAll(Pageable pageable);

    void delete(Long id);
}
