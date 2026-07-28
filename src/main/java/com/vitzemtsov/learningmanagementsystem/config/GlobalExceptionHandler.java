package com.vitzemtsov.learningmanagementsystem.config;

import com.vitzemtsov.learningmanagementsystem.dto.response.ErrorResponse;
import com.vitzemtsov.learningmanagementsystem.exception.*;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        log.warn("Resource not found: type={}, id={}", ex.getResourceType(), ex.getResourceId());
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getResourceType().toUpperCase() + "NOT_FOUND",
                ex.getMessage(),
                ex.getResourceId());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CourseUsedInSchedulesException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleCourseUsedInSchedules(CourseUsedInSchedulesException ex) {
        log.warn("Attempt to delete course used in schedules: courseId={}", ex.getCourseId());
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                "COURSE_IN_USE",
                ex.getMessage(),
                ex.getCourseId()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(ScheduleIncorrectTimeException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleScheduleIncorrectTime(ScheduleIncorrectTimeException ex) {
        log.warn("Incorrect schedule time: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "INVALID_SCHEDULE_TIME",
                ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(StudentLeftWithoutGroupException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleStudentLeftWithoutGroup(StudentLeftWithoutGroupException ex) {
        log.warn("Attempt to delete group that would leave student without groups: studentId={}, name={}",
                ex.getStudentId(), ex.getStudentName());

        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                "STUDENT_LEFT_WITHOUT_GROUP",
                ex.getMessage(),
                ex.getStudentId()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(StudentBelowMinGroupsException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleStudentBelowMinGroups(StudentBelowMinGroupsException ex) {
        log.warn("Student below min groups: id={}, current={}, min={}",
                ex.getStudentId(), ex.getCurrentGroupsCount(), ex.getMinGroupsRequired());

        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                "STUDENT_BELOW_MIN_GROUPS",
                ex.getMessage(),
                ex.getStudentId()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(TeacherTimeConflictException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleTeacherTimeConflict(TeacherTimeConflictException ex) {
        log.warn("Time conflict for teacher: id={}, period=[{}, {})",
                ex.getTeacherId(), ex.getStartTime(), ex.getEndTime());

        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                "TEACHER_TIME_CONFLICT",
                ex.getMessage(),
                ex.getTeacherId()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(GroupsNotFoundException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleGroupsNotFound(GroupsNotFoundException ex) {
        log.warn("Groups not found: {}", ex.getMissingGroupIds());

        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "GROUPS_NOT_FOUND",
                ex.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
