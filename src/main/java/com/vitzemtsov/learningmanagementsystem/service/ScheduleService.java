package com.vitzemtsov.learningmanagementsystem.service;

import com.vitzemtsov.learningmanagementsystem.dto.request.ScheduleRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ScheduleService {

    ScheduleResponse create(ScheduleRequest request);

    ScheduleResponse update(Long id, ScheduleRequest request);

    ScheduleResponse getById(Long id);

    Page<@NonNull ScheduleResponse> getAll(Pageable pageable);

    void delete(Long id);

    Page<@NonNull ScheduleResponse> getByGroupId(Long id, Pageable pageable);

    Page<@NonNull ScheduleResponse> getByTeacherId(Long id, Pageable pageable);

    void deleteOldSchedules();
}
