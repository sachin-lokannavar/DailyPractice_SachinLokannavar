package com.example.service;

import com.example.bean.Employee;
import com.example.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Validation Logic
    private void validateEmployeeTask(Employee emp) {
        List<String> validPriorities = Arrays.asList("low", "medium", "high");
        List<String> validStatuses = Arrays.asList("pending", "in-progress", "completed");

        if (emp.getPriority() == null || !validPriorities.contains(emp.getPriority().toLowerCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Priority. Must be low, medium, or high.");
        }
        if (emp.getStatus() == null || !validStatuses.contains(emp.getStatus().toLowerCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Status. Must be pending, in-progress, or completed.");
        }
    }

    @Override
    public Employee createEmployeeTask(Employee employee) {
        if (repository.existsById(employee.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ID already exists.");
        }
        validateEmployeeTask(employee);
        return repository.save(employee);
    }

    @Override
    public Employee updateEmployeeTask(Employee employee) {
        if (!repository.existsById(employee.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task/Employee not found.");
        }
        validateEmployeeTask(employee);
        return repository.save(employee);
    }

    @Override
    public void deleteEmployeeTask(Integer id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task/Employee not found.");
        }
        repository.deleteById(id);
    }

    @Override
    public List<Employee> getAllEmployeeTasks() {
        return repository.findAll();
    }

    @Override
    public List<Employee> searchByStatus(String status) {
        return repository.findByStatusIgnoreCase(status);
    }

    @Override
    public List<Employee> getByPriority(String priority) {
        return repository.findByPriority(priority);
    }

    @Override
    public List<Employee> getOverdueTasks() {
        return repository.findByDueDateBeforeAndStatusNot(LocalDate.now(), "completed");
    }
}