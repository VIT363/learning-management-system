package com.vitzemtsov.learningmanagementsystem.service.impl;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Student;
import com.vitzemtsov.learningmanagementsystem.exception.ResourceNotFoundException;
import com.vitzemtsov.learningmanagementsystem.exception.StudentBelowMinGroupsException;
import com.vitzemtsov.learningmanagementsystem.exception.StudentLeftWithoutGroupException;
import com.vitzemtsov.learningmanagementsystem.mapper.GroupMapper;
import com.vitzemtsov.learningmanagementsystem.repository.GroupRepository;
import com.vitzemtsov.learningmanagementsystem.repository.StudentRepository;
import com.vitzemtsov.learningmanagementsystem.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Transactional
@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final StudentRepository studentRepository;
    private final GroupMapper groupMapper;

    final int MIN_GROUPS_PER_STUDENT = 1;

    @Transactional
    @Override
    public GroupResponse create(GroupRequest groupRequest) {
        Group group = groupMapper.toEntity(groupRequest);
        Group save = groupRepository.save(group);
        return groupMapper.toResponse(save);
    }

    @Transactional
    @Override
    public GroupResponse update(Long id, GroupRequest groupRequest) {
        Group updated = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group", id));

        if (groupRequest.getName() != null) {
            updated.setName(groupRequest.getName());
        }
        return groupMapper.toResponse(updated);
    }

    @Transactional
    @Override
    public GroupResponse getById(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group", id));

        return groupMapper.toResponse(group);
    }

    @Transactional
    @Override
    public Page<@NonNull GroupResponse> getAll(Pageable pageable) {
        return groupRepository.findAll(pageable)
                .map(groupMapper::toResponse);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group", id));

        for (Student student : group.getStudents()) {
            if (student.getGroups().size() == MIN_GROUPS_PER_STUDENT) {
                String fullName = student.getFirstName() + " " + student.getLastName();
                throw new StudentLeftWithoutGroupException(student.getId(), fullName);
            }
        }

        for (Student student : new HashSet<>(group.getStudents())) {
            group.removeStudent(student);
        }

        groupRepository.delete(group);
    }

    @Transactional
    @Override
    public void addStudentToGroup(Long groupId, Long studentId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("Group", groupId));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));

        group.addStudent(student);
    }

    @Transactional
    @Override
    public void removeStudentFromGroup(Long groupId, Long studentId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("Group", groupId));
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));

        if (student.getGroups().size() == MIN_GROUPS_PER_STUDENT) {
            throw new StudentBelowMinGroupsException(studentId, student.getGroups().size(), MIN_GROUPS_PER_STUDENT);
        }

        group.removeStudent(student);
    }
}
