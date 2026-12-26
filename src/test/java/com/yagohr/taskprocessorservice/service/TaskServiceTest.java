package com.yagohr.taskprocessorservice.service;

import com.yagohr.taskprocessorservice.domain.Payload;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.security.Provider;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    TaskService taskService = new TaskService();

    @Test
    void executeTask() {
        Payload payload = new Payload();
        payload.setDurationMs(1000);
        assertTrue(taskService.validPayload(payload));
    }

    @Test
    void executeTaskInvalid() {
        Payload payload = new Payload();
        payload.setDurationMs(1000000000);
        assertFalse(taskService.validPayload(payload));
        payload.setDurationMs(-1);
        assertFalse(taskService.validPayload(payload));
    }

    @Test
    void executeTaskNull() {
        assertFalse(taskService.validPayload(null));
    }
}