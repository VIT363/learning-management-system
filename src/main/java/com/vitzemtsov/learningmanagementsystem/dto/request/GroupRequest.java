package com.vitzemtsov.learningmanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GroupRequest {

    @NotBlank(message = "Group name is required")
    @Size(max = 50, message = "Group name must be between 1 and 50 characters")
    private String name;
}
