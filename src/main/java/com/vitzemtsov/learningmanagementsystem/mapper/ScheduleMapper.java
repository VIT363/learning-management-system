package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.ScheduleRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.ScheduleResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Schedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = TeacherMapper.class)
public interface ScheduleMapper {

    @Mapping(target = "courseName", source = "course.name")
    @Mapping(target = "groupName", source = "group.name")
    @Mapping(target = "teacher", source = "course.teacher")
    ScheduleResponse toResponse(Schedule schedule);

    @Mapping(target = "course", ignore = true)
    @Mapping(target = "group", ignore = true)
    Schedule toEntity(ScheduleRequest request);
}
