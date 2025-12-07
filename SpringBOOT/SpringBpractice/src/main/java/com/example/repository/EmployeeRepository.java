package com.example.repository;

import com.example.bean.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    
    // Search by status (case insensitive)
    List<Employee> findByStatusIgnoreCase(String status);
    
    // Filter by priority
    List<Employee> findByPriority(String priority);
    
    // Overdue logic: Due date before today AND status is NOT completed
    List<Employee> findByDueDateBeforeAndStatusNot(LocalDate date, String status);
}
