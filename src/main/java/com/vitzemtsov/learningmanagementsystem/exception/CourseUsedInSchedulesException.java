package com.vitzemtsov.learningmanagementsystem.exception;

import lombok.Getter;

@Getter
public class CourseUsedInSchedulesException extends RuntimeException {

    private final Long courseId;

    public CourseUsedInSchedulesException(Long courseId) {
        super("Course with id " + courseId + " is used in schedule and cannot be deleted");
        this.courseId = courseId;
    }
}
