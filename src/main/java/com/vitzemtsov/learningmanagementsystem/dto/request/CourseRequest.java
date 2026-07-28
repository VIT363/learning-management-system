package com.vitzemtsov.learningmanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequest {

    @NotBlank(message = "Course name is required")
    @Size(max = 50, message = "Course name must be between 1 and 50 characters")
    private String name;

    @NotBlank(message = "Course description is required")
    @Size(max = 1000, message = "Course description must be between 1 and 1000 characters")
    private String description;

    @NotNull(message = "Teacher ID is required")
    private Long teacherId;
}
