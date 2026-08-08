package com.vitzemtsov.learningmanagementsystem.exception;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class TeacherTimeConflictException extends RuntimeException {
    private final Long teacherId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    public TeacherTimeConflictException(Long teacherId, LocalDateTime startTime, LocalDateTime endTime) {
        super(String.format(
                "Teacher (id=%d) is already busy during [%s, %s)",
                teacherId, startTime, endTime
        ));
        this.teacherId = teacherId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
