package com.vitzemtsov.learningmanagementsystem.exception;

import lombok.Getter;

@Getter
public class StudentLeftWithoutGroupException extends RuntimeException {
    private final Long studentId;
    private final String studentName;

    public StudentLeftWithoutGroupException(Long studentId, String studentName) {
        super("Cannot delete group because student '" + studentName + "' (id=" + studentId + ") would be left without any group");
        this.studentId = studentId;
        this.studentName = studentName;
    }
}
