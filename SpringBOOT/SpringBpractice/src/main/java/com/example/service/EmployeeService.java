package com.example.service;

import com.example.bean.Employee;
import java.util.List;

public interface EmployeeService {
    Employee createEmployeeTask(Employee employee);
    Employee updateEmployeeTask(Employee employee);
    void deleteEmployeeTask(Integer id);
    List<Employee> getAllEmployeeTasks();
    List<Employee> searchByStatus(String status);
    List<Employee> getByPriority(String priority);
    List<Employee> getOverdueTasks();
}