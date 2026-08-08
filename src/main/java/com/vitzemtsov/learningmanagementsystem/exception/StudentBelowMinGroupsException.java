package com.vitzemtsov.learningmanagementsystem.exception;

import lombok.Getter;

@Getter
public class StudentBelowMinGroupsException extends RuntimeException {
    private final Long studentId;
    private final int currentGroupsCount;
    private final int minGroupsRequired;

    public StudentBelowMinGroupsException(Long studentId, int currentGroupsCount, int minGroupsRequired) {
        super(String.format(
                "Student (id=%d) belongs to %d group(s), but must belong to at least %d group(s)",
                studentId, currentGroupsCount, minGroupsRequired
        ));
        this.studentId = studentId;
        this.currentGroupsCount = currentGroupsCount;
        this.minGroupsRequired = minGroupsRequired;
    }
}
