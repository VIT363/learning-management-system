package com.vitzemtsov.learningmanagementsystem.service;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GroupService {

    GroupResponse create(GroupRequest groupRequest);

    GroupResponse update(Long id, GroupRequest groupRequest);

    GroupResponse getById(Long id);

    Page<@NonNull GroupResponse> getAll(Pageable pageable);

    void delete(Long id);

    void addStudentToGroup(Long groupId, Long studentId);

    void removeStudentFromGroup(Long groupId, Long studentId);
}
