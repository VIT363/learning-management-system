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

    void delete(Long id);

    void deleteOldSchedules();

    Page<@NonNull ScheduleResponse> getSchedules(Long groupId,
                                                 Long teacherId,
                                                 Pageable pageable);
}
