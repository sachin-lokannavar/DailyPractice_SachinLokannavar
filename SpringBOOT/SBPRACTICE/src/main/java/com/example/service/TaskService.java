package com.example.taskmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.Arrays;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    // Helper method to validate Priority and Status
    private void validateTask(Task task) {
        List<String> validPriorities = Arrays.asList("low", "medium", "high");
        List<String> validStatuses = Arrays.asList("pending", "in-progress", "completed");

        if (!validPriorities.contains(task.getPriority().toLowerCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Priority. Must be low, medium, or high.");
        }
        if (!validStatuses.contains(task.getStatus().toLowerCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Status. Must be pending, in-progress, or completed.");
        }
    }

    public Task createTask(Task task) {
        if (repository.existsById(task.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Task with this ID already exists.");
        }
        validateTask(task);
        return repository.save(task);
    }

    public Task updateTask(Task task) {
        if (!repository.existsById(task.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found.");
        }
        validateTask(task);
        return repository.save(task);
    }
}