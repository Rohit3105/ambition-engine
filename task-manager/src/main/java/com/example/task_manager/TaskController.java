package com.example.task_manager;

import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    public TaskController(TaskService taskService, UserRepository userRepository) {
        this.taskService = taskService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Task> getTasks(Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        return taskService.getTasksByUser(user);
    }

    @PostMapping
    public void addTask(@RequestBody Task task, Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        taskService.saveTask(task, user);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id, Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        taskService.deleteTask(id, user);
    }

    @PatchMapping("/{id}/toggle")
    public void toggleTask(@PathVariable Long id, Principal principal) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        taskService.toggleComplete(id, user);
    }
}