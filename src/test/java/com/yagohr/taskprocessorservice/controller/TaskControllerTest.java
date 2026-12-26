package com.yagohr.taskprocessorservice.controller;

import com.yagohr.taskprocessorservice.domain.Payload;
import com.yagohr.taskprocessorservice.domain.Task;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //@Autowired
    //private TaskRepository taskRepository;

    @Test
    void createTaskSuccessful () throws Exception {
        Task task = new Task();
        task.setMaxRetries(2);
        Payload payload = new Payload();
        payload.setDurationMs(10000);
        task.setPayload(payload);
        task.setTaskType("a");

        String response = mockMvc.perform(post("/createTask")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"taskType\":\"SLEEP_TASK\",\"payload\":{\"durationMs\":5000},\"maxRetries\":2}"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertEquals(response, "Task executed");
    }

}