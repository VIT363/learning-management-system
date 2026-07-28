package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(target = "studentCount", expression = "java(group.getStudents().size())")
    GroupResponse toResponse(Group group);

    Group toEntity(GroupRequest request);

}
