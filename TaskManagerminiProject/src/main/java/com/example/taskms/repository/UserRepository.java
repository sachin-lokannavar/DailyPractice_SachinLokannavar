package com.example.taskms.repository;

import com.example.taskms.entity.User;
import com.example.taskms.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// -------------------------------
// MAIN PUBLIC INTERFACE (must be public)
// -------------------------------
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

// -------------------------------
// SECOND INTERFACE (cannot be public)
// -------------------------------
interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(User user);
}
