package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.entity.User;
import com.example.entity.Task;
import java.util.Optional;
import java.util.List;


// ==========================================================
// COMBINED REPOSITORIES — ONLY ONE CAN BE PUBLIC
// Public interface MUST match the filename (UserRepository)
// TaskRepository must NOT be public
// ==========================================================

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(String username);
}
 