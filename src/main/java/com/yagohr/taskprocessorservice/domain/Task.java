package com.yagohr.taskprocessorservice.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Task {
    private String taskType;
    private Payload payload;
    private int maxRetries;
}
