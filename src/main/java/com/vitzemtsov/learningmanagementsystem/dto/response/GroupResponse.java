package com.vitzemtsov.learningmanagementsystem.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class GroupResponse {

    private Long id;

    private String name;

    private Set<String> students;
}