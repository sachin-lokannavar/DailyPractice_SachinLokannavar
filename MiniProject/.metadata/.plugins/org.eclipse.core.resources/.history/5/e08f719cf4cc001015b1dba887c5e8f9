
package com.example.taskms.controller;

import com.example.taskms.entity.Task;
import com.example.taskms.entity.User;
import com.example.taskms.repository.TaskRepository;
import com.example.taskms.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/sd")
public class SDController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public SDController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/tasks/{username}")
    public ResponseEntity<?> myTasks(@PathVariable String username) {
        var ou = userRepository.findByUsername(username);
        if (ou.isEmpty()) return ResponseEntity.notFound().build();
        User u = ou.get();
        List<Task> tasks = taskRepository.findByAssignedTo(u);
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/task/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody String status) {
        return taskRepository.findById(id).map(t -> {
            t.setStatus(status.replaceAll("\"", "")); // remove quotes if sent as raw JSON string
            return ResponseEntity.ok(taskRepository.save(t));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
