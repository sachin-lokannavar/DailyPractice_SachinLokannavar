
package com.example.taskms.repository;

import com.example.taskms.entity.Task;
import com.example.taskms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(User user);
}
