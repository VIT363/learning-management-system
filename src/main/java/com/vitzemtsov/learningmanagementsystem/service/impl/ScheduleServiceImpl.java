package com.vitzemtsov.learningmanagementsystem.service.impl;

import com.vitzemtsov.learningmanagementsystem.dto.request.ScheduleRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Course;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Schedule;
import com.vitzemtsov.learningmanagementsystem.exception.ResourceNotFoundException;
import com.vitzemtsov.learningmanagementsystem.exception.ScheduleIncorrectTimeException;
import com.vitzemtsov.learningmanagementsystem.exception.TeacherTimeConflictException;
import com.vitzemtsov.learningmanagementsystem.mapper.ScheduleMapper;
import com.vitzemtsov.learningmanagementsystem.repository.CourseRepository;
import com.vitzemtsov.learningmanagementsystem.repository.GroupRepository;
import com.vitzemtsov.learningmanagementsystem.repository.ScheduleRepository;
import com.vitzemtsov.learningmanagementsystem.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Transactional
@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;
    private final CourseRepository courseRepository;
    private final GroupRepository groupRepository;

    public final int TIME_TO = 5;
    public final int TIME_AFTER = 5;

    @Override
    @Transactional
    public ScheduleResponse create(ScheduleRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));
        Group group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new ResourceNotFoundException("Group", request.getGroupId()));

        if (request.getStartTime() == null || request.getEndTime() == null) {
            throw new ScheduleIncorrectTimeException("Start and end times are required");
        }
        if (!request.getStartTime().isBefore(request.getEndTime())) {
            throw new ScheduleIncorrectTimeException("Start time must be before end time");
        }

        Long teacherId = course.getTeacher().getId();

        LocalDateTime startWithBuffer = request.getStartTime().minusMinutes(TIME_TO);
        LocalDateTime endWithBuffer = request.getEndTime().plusMinutes(TIME_AFTER);

        boolean conflict = scheduleRepository.existsByCourse_Teacher_IdAndStartTimeLessThanAndEndTimeGreaterThan(
                teacherId, endWithBuffer, startWithBuffer);

        if (conflict) {
            throw new TeacherTimeConflictException(teacherId, endWithBuffer, startWithBuffer);
        }

        Schedule schedule = scheduleMapper.toEntity(request);
        schedule.setCourse(course);
        schedule.setGroup(group);

        Schedule saved = scheduleRepository.save(schedule);
        return scheduleMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ScheduleResponse update(Long id, ScheduleRequest request) {
        Schedule existing = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule", id));

        if (request.getCourseId() != null) {
            Course course = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));
            existing.setCourse(course);
        }
        if (request.getGroupId() != null) {
            Group group = groupRepository.findById(request.getGroupId())
                    .orElseThrow(() -> new ResourceNotFoundException("Group", request.getGroupId()));
            existing.setGroup(group);
        }
        if (request.getStartTime() != null) {
            existing.setStartTime(request.getStartTime());
        }
        if (request.getEndTime() != null) {
            existing.setEndTime(request.getEndTime());
        }

        Schedule updated = scheduleRepository.save(existing);
        return scheduleMapper.toResponse(updated);
    }

    @Transactional
    @Override
    public ScheduleResponse getById(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule", id));

        return scheduleMapper.toResponse(schedule);
    }

    @Transactional
    @Override
    public Page<@NonNull ScheduleResponse> getAll(Pageable pageable) {
        return scheduleRepository.findAll(pageable)
                .map(scheduleMapper::toResponse);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Schedule", id);
        }
        scheduleRepository.deleteById(id);
    }

    @Transactional
    @Override
    public Page<@NonNull ScheduleResponse> getByGroupId(Long id, Pageable pageable) {
        return scheduleRepository.findByGroupId(id, pageable)
                .map(scheduleMapper::toResponse);
    }

    @Transactional
    @Override
    public Page<@NonNull ScheduleResponse> getByTeacherId(Long id, Pageable pageable) {
        return scheduleRepository.findByCourse_Teacher_Id(id, pageable)
                .map(scheduleMapper::toResponse);
    }

    @Scheduled(cron = "${app.scheduler.cron}")
    @Transactional
    public void deleteOldSchedules() {
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        scheduleRepository.deleteByEndTimeBefore(oneYearAgo);
    }
}
