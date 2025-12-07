package com.example.controller;

import com.example.bean.Employee;
import com.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task") // Keeping URL as /task per your requirements
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping
    public ResponseEntity<Employee> addTask(@RequestBody Employee employee) {
        Employee created = service.createEmployeeTask(employee);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Employee> updateTask(@RequestBody Employee employee) {
        Employee updated = service.updateEmployeeTask(employee);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        service.deleteEmployeeTask(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public List<Employee> getAllTasks() {
        return service.getAllEmployeeTasks();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchByStatus(@RequestParam(required = false) String status) {
        if (status == null || status.trim().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(service.searchByStatus(status), HttpStatus.OK);
    }

    @GetMapping("/priority/{priority}")
    public List<Employee> getByPriority(@PathVariable String priority) {
        return service.getByPriority(priority);
    }

    @GetMapping("/overdue")
    public List<Employee> getOverdueTasks() {
        return service.getOverdueTasks();
    }
}