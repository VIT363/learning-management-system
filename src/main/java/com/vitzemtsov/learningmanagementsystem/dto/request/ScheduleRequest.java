package com.vitzemtsov.learningmanagementsystem.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ScheduleRequest {

    @NotNull(message = "Course ID is required")
    private Long courseId;

    @NotNull(message = "Group ID is required")
    private Long groupId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
