package com.vitzemtsov.learningmanagementsystem.service.impl;

import com.vitzemtsov.learningmanagementsystem.dto.request.StudentRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.StudentResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Student;
import com.vitzemtsov.learningmanagementsystem.exception.GroupsNotFoundException;
import com.vitzemtsov.learningmanagementsystem.exception.ResourceNotFoundException;
import com.vitzemtsov.learningmanagementsystem.mapper.StudentMapper;
import com.vitzemtsov.learningmanagementsystem.repository.GroupRepository;
import com.vitzemtsov.learningmanagementsystem.repository.StudentRepository;
import com.vitzemtsov.learningmanagementsystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Transactional
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper mapper;
    private final GroupRepository groupRepository;

    @Override
    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (request.getGroupIds() == null || request.getGroupIds().isEmpty()) {
            throw new IllegalArgumentException("Student must belong to at least one group");
        }

        Set<Group> newGroups = getGroupsOrThrow(request.getGroupIds());

        Student student = mapper.toEntity(request);
        Student saved = studentRepository.save(student);

        for (Group group : newGroups) {
            group.addStudent(saved);
        }

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        if (request.getFirstName() != null) {
            existing.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            existing.setLastName(request.getLastName());
        }

        if (request.getGroupIds() != null) {
            if (request.getGroupIds().isEmpty()) {
                throw new IllegalArgumentException("Student must belong to at least one group");
            }

            Set<Group> newGroups = getGroupsOrThrow(request.getGroupIds());

            Set<Group> oldGroups = new HashSet<>(existing.getGroups());
            for (Group group : oldGroups) {
                group.removeStudent(existing);
            }

            for (Group group : newGroups) {
                group.addStudent(existing);
            }
        }

        Student updated = studentRepository.save(existing);
        return mapper.toResponse(updated);
    }

    @Transactional
    @Override
    public StudentResponse getById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        return mapper.toResponse(student);
    }

    @Transactional
    @Override
    public Page<@NonNull StudentResponse> getAll(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));

        Set<Group> groups = new HashSet<>(student.getGroups());
        for (Group group : groups) {
            group.removeStudent(student);
        }

        studentRepository.delete(student);
    }

    @Transactional
    public Set<Group> getGroupsOrThrow(Set<Long> groupIds) {
        Set<Group> groups = new HashSet<>(groupRepository.findAllById(groupIds));

        if (groups.size() != groupIds.size()) {
            throw new GroupsNotFoundException(groupIds);
        }

        return groups;
    }
}
