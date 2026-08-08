package com.vitzemtsov.learningmanagementsystem.service;

import com.vitzemtsov.learningmanagementsystem.dto.request.StudentRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.StudentResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    StudentResponse create(StudentRequest request);

    StudentResponse update(Long id, StudentRequest request);

    StudentResponse getById(Long id);

    Page<@NonNull StudentResponse> getAll(Pageable pageable);

    void delete(Long id);
}
