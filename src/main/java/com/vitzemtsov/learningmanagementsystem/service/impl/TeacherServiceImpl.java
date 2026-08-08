package com.vitzemtsov.learningmanagementsystem.service.impl;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import com.vitzemtsov.learningmanagementsystem.exception.ResourceNotFoundException;
import com.vitzemtsov.learningmanagementsystem.mapper.TeacherMapper;
import com.vitzemtsov.learningmanagementsystem.repository.TeacherRepository;
import com.vitzemtsov.learningmanagementsystem.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@RequiredArgsConstructor
@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository repository;
    private final TeacherMapper mapper;

    @Override
    public TeacherResponse create(TeacherRequest request) {
        Teacher teacher = mapper.toEntity(request);
        Teacher saved = repository.save(teacher);
        return mapper.toResponse(saved);
    }

    @Transactional
    @Override
    public TeacherResponse update(Long id, TeacherRequest request) {
        Teacher update = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher", id));
        if (request.getFirstName() != null) {
            update.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            update.setLastName(request.getLastName());
        }

        return mapper.toResponse(update);
    }

    @Transactional
    @Override
    public TeacherResponse getById(Long id) {
        Teacher teacher = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher", id));

        return mapper.toResponse(teacher);
    }

    @Transactional
    @Override
    public Page<@NonNull TeacherResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Teacher", id);
        }
        repository.deleteById(id);
    }
}
