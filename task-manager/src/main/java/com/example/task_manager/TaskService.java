package com.example.task_manager;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getTasksByUser(User user) {
        return taskRepository.findByUserId(user.getId());
    }

    public void saveTask(Task task, User user) {
        task.setUser(user);
        taskRepository.save(task);
    }

    public void deleteTask(Long id, User user) {
        Optional<Task> task = taskRepository.findById(id);
        // Security Check: Only delete if the task belongs to the logged-in user
        if (task.isPresent() && task.get().getUser().getId().equals(user.getId())) {
            taskRepository.deleteById(id);
        }
    }

    public void toggleComplete(Long id, User user) {
        Optional<Task> task = taskRepository.findById(id);
        if (task.isPresent() && task.get().getUser().getId().equals(user.getId())) {
            Task t = task.get();
            t.setCompleted(!t.isCompleted());
            taskRepository.save(t);
        }
    }
}