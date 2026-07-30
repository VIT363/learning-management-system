package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.TeacherRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.TeacherResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherResponse toResponse(Teacher teacher);

    Teacher toEntity(TeacherRequest request);
}
