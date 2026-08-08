package com.vitzemtsov.learningmanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class StudentRequest {

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name must be between 1 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name must be between 1 and 50 characters")
    private String lastName;

    @Size(min = 1, message = "Student must be assigned to at least one group")
    private Set<Long> groupIds;
}
