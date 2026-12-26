package com.yagohr.taskprocessorservice.service;

import com.yagohr.taskprocessorservice.domain.Payload;
import com.yagohr.taskprocessorservice.domain.Task;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {
    public String executeTask (Task task) throws Exception {
        if (validPayload(task.getPayload())) {
            Thread.sleep(task.getPayload().getDurationMs());
            return "Task executed";
        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Duration must be greater than zero and less than 30s"
            );
        }
    }

    private boolean validPayload (Payload payload) {

        if (payload == null)
            return false;

        int duration = payload.getDurationMs();

        if (duration > 30000 || duration < 1)
            return false;
        return true;
    }
}
