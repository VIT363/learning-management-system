package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.GroupRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.GroupResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(target = "students", expression = "java(mapStudents(group.getStudents()))")
    GroupResponse toResponse(Group group);

    Group toEntity(GroupRequest request);

    default Set<String> mapStudents(Set<Student> students) {
        if (students == null) {
            return Set.of();
        }
        return students.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.toSet());
    }
}
