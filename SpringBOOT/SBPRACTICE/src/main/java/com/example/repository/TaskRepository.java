package com.example.taskmanager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {
    // Custom query for case-insensitive search
    List<Task> findByStatusIgnoreCase(String status);
    
    // Custom query for priority
    List<Task> findByPriority(String priority);
    
    // Custom query for overdue: Date is before today AND status is NOT completed
    List<Task> findByDueDateBeforeAndStatusNot(LocalDate date, String status);
}