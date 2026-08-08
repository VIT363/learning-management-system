package com.vitzemtsov.learningmanagementsystem.support;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class TestPage<T> {

    private List<T> content;
    private long totalElements;
}