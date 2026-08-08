package com.vitzemtsov.learningmanagementsystem.service.impl;

import com.vitzemtsov.learningmanagementsystem.dto.request.CourseRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.CourseResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Course;
import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import com.vitzemtsov.learningmanagementsystem.exception.CourseUsedInSchedulesException;
import com.vitzemtsov.learningmanagementsystem.exception.ResourceNotFoundException;
import com.vitzemtsov.learningmanagementsystem.mapper.CourseMapper;
import com.vitzemtsov.learningmanagementsystem.repository.CourseRepository;
import com.vitzemtsov.learningmanagementsystem.repository.ScheduleRepository;
import com.vitzemtsov.learningmanagementsystem.repository.TeacherRepository;
import com.vitzemtsov.learningmanagementsystem.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    @Override
    public CourseResponse create(CourseRequest request) {
        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Teacher", request.getTeacherId()));

        Course course = courseMapper.toEntity(request);
        course.setTeacher(teacher);

        Course saved = courseRepository.save(course);
        return courseMapper.toResponse(saved);
    }

    @Transactional
    @Override
    public CourseResponse getById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        return courseMapper.toResponse(course);
    }

    @Transactional
    @Override
    public Page<@NonNull CourseResponse> getAll(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(courseMapper::toResponse);
    }

    @Transactional
    @Override
    public CourseResponse update(Long id, CourseRequest request) {
        Course updated = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));

        if (request.getName() != null) {
            updated.setName(request.getName());
        }
        if (request.getDescription() != null) {
            updated.setDescription(request.getDescription());
        }
        if (request.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(request.getTeacherId())
                    .orElseThrow(() -> new ResourceNotFoundException("Teacher", request.getTeacherId()));
            updated.setTeacher(teacher);
        }
        Course saved = courseRepository.save(updated);
        return courseMapper.toResponse(saved);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!courseRepository.existsById(id))
            throw new ResourceNotFoundException("Course", id);

        if (scheduleRepository.existsByCourseId(id)) {
            throw new CourseUsedInSchedulesException(id);
        }

        courseRepository.deleteById(id);
    }
}
