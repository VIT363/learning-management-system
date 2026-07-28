package com.vitzemtsov.learningmanagementsystem.mapper;

import com.vitzemtsov.learningmanagementsystem.dto.request.StudentRequest;
import com.vitzemtsov.learningmanagementsystem.dto.response.StudentResponse;
import com.vitzemtsov.learningmanagementsystem.entity.Group;
import com.vitzemtsov.learningmanagementsystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentResponse response(Student student);

    @Mapping(target = "groups", ignore = true)  // в сервисе заполнить!
    Student toEntity(StudentRequest request);

    default Set<String> map(Set<Group> groups) {
        if (groups == null) {
            return null;
        }
        return groups.stream()
                .map(Group::getName)
                .collect(Collectors.toSet());
    }
}
