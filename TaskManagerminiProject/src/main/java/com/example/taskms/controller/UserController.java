package com.example.taskms.controller;

import com.example.taskms.dto.AuthRequest;
import com.example.taskms.dto.AuthResponse;
import com.example.taskms.entity.Task;
import com.example.taskms.entity.User;
import com.example.taskms.repository.TaskRepository;
import com.example.taskms.repository.UserRepository;
import com.example.taskms.security.JwtUtil;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public UserController(UserRepository userRepository,
                          TaskRepository taskRepository,
                          BCryptPasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil,
                          AuthenticationManager authManager) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authManager = authManager;
    }

    // --------------------------------------------------------
    // AUTH SECTION
    // --------------------------------------------------------

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User u = new User(req.getUsername(),
                          passwordEncoder.encode(req.getPassword()),
                          req.getRole());
        userRepository.save(u);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return ResponseEntity.ok(new AuthResponse(token, user.getRole()));
    }

    // --------------------------------------------------------
    // TEAM LEAD SECTION
    // --------------------------------------------------------

    @PostMapping("/teamlead/task")
    public Task createTask(@RequestBody Task task) {
        if (task.getStatus() == null) task.setStatus("NEW");
        return taskRepository.save(task);
    }

    @PutMapping("/teamlead/task/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Task newTask) {
        return taskRepository.findById(id).map(task -> {
            task.setTitle(newTask.getTitle());
            task.setDescription(newTask.getDescription());
            task.setStatus(newTask.getStatus());
            return ResponseEntity.ok(taskRepository.save(task));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/teamlead/task/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) return ResponseEntity.notFound().build();
        taskRepository.deleteById(id);
        return ResponseEntity.ok("Task deleted");
    }

    @PostMapping("/teamlead/allocate/{taskId}/{userId}")
    public ResponseEntity<?> allocateTask(@PathVariable Long taskId, @PathVariable Long userId) {
        Optional<Task> taskOpt = taskRepository.findById(taskId);
        Optional<User> userOpt = userRepository.findById(userId);

        if (taskOpt.isEmpty() || userOpt.isEmpty()) return ResponseEntity.notFound().build();
        Task task = taskOpt.get();
        task.setAssignedTo(userOpt.get());
        taskRepository.save(task);

        return ResponseEntity.ok(task);
    }

    @GetMapping("/teamlead/tasks")
    public List<Task> allTasks() {
        return taskRepository.findAll();
    }

    // --------------------------------------------------------
    // SOFTWARE DEVELOPER SECTION
    // --------------------------------------------------------

    @GetMapping("/sd/tasks/{username}")
    public ResponseEntity<?> getMyTasks(@PathVariable String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return ResponseEntity.notFound().build();

        List<Task> tasks = taskRepository.findByAssignedTo(user);
        return ResponseEntity.ok(tasks);
    }

    @PatchMapping("/sd/task/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody String status) {
        return taskRepository.findById(id).map(task -> {
            task.setStatus(status.replace("\"", ""));  // Clean raw JSON strings
            return ResponseEntity.ok(taskRepository.save(task));
        }).orElse(ResponseEntity.notFound().build());
    }
}

