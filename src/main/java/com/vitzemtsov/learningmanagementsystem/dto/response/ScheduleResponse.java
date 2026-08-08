package com.vitzemtsov.learningmanagementsystem.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@JsonPropertyOrder({"id", "groupName", "courseName", "teacherName", "startTime", "endTime"})
public class ScheduleResponse {

    private Long id;

    private String courseName;

    private String groupName;

    private TeacherResponse teacher;

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
