package com.vitzemtsov.learningmanagementsystem.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponse {

    private Long id;

    private String name;

    private String description;

    private Long teacherId;

    private String teacherFirstName;

    private String teacherLastName;
}
