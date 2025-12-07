
package com.example.taskms.controller;

import com.example.taskms.entity.Task;
import com.example.taskms.entity.User;
import com.example.taskms.repository.TaskRepository;
import com.example.taskms.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/teamlead")
public class TeamLeadController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TeamLeadController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/task")
    public Task createTask(@RequestBody Task task) {
        if (task.getStatus() == null) task.setStatus("NEW");
        return taskRepository.save(task);
    }

    @PutMapping("/task/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Task newTask) {
        return taskRepository.findById(id).map(t -> {
            t.setTitle(newTask.getTitle());
            t.setDescription(newTask.getDescription());
            t.setStatus(newTask.getStatus());
            return ResponseEntity.ok(taskRepository.save(t));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/task/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) return ResponseEntity.notFound().build();
        taskRepository.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }

    @PostMapping("/allocate/{taskId}/{userId}")
    public ResponseEntity<?> allocate(@PathVariable Long taskId, @PathVariable Long userId) {
        var ot = taskRepository.findById(taskId);
        var ou = userRepository.findById(userId);
        if (ot.isEmpty() || ou.isEmpty()) return ResponseEntity.notFound().build();
        Task t = ot.get();
        User u = ou.get();
        t.setAssignedTo(u);
        taskRepository.save(t);
        return ResponseEntity.ok(t);
    }

    @GetMapping("/tasks")
    public List<Task> allTasks() {
        return taskRepository.findAll();
    }
}
