package com.example.taskmanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository repository;

    // POST: Add a new task
    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        Task created = taskService.createTask(task);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // PUT: Update a task
    @PutMapping
    public ResponseEntity<Task> updateTask(@RequestBody Task task) {
        Task updated = taskService.updateTask(task);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // DELETE: Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        repository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // GET: Retrieve all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    // GET: Search by status (Case insensitive)
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchByStatus(@RequestParam(required = false) String status) {
        if (status == null || status.trim().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(repository.findByStatusIgnoreCase(status), HttpStatus.OK);
    }

    // GET: Filter by priority
    @GetMapping("/priority/{priority}")
    public List<Task> getByPriority(@PathVariable String priority) {
        return repository.findByPriority(priority);
    }

    // GET: Overdue tasks (Due before today AND not completed)
    @GetMapping("/overdue")
    public List<Task> getOverdueTasks() {
        return repository.findByDueDateBeforeAndStatusNot(LocalDate.now(), "completed");
    }
}