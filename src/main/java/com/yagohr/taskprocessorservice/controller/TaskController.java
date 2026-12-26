package com.yagohr.taskprocessorservice.controller;

import com.yagohr.taskprocessorservice.domain.Task;
import com.yagohr.taskprocessorservice.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("createTask")
    public String createTask(@RequestBody Task task) throws Exception {
        return taskService.executeTask(task);
    }
}
