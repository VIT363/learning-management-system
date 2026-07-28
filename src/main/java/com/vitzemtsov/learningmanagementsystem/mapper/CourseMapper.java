package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.CourseRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.CourseResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "teacherFirstName", source = "teacher.firstName")
    @Mapping(target = "teacherLastName", source = "teacher.lastName")
    CourseResponse toResponse(Course course);

    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseRequest request);
}