package com.example.task_manager;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // This line MUST be here for the Controller to stop being red:
    List<Task> findByUserId(Long userId);
}