package com.example.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.repo.UserRepository;
 // <-- still valid
import com.example.entity.User;
import com.example.entity.Task;

import java.util.Optional;
import java.util.List;

// =======================================================
// Combined Service File
// Only ONE public class (UserService)
// TaskService must NOT be public
// =======================================================

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}


// -------------------------------------------------------
// Package-private TaskService (Spring STILL detects it!)
// -------------------------------------------------------

@Service
class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public Task create(Task task) {
        return taskRepository.save(task);
    }

    public Optional<Task> get(Long id) {
        return taskRepository.findById(id);
    }

    public List<Task> list() {
        return taskRepository.findAll();
    }

    public List<Task> listByUser(String username) {
        return taskRepository.findByAssignedTo(username);
    }

    public Task update(Task task) {
        return taskRepository.save(task);
    }

    public void delete(Long id) {
        taskRepository.deleteById(id);
    }
}
