package com.example.task_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskManagerApplication.class, args);
	}

// ... inside the TaskManagerApplication class ...

    @Bean
    CommandLineRunner initDatabase(TaskRepository repository) {
        return args -> {
            repository.save(new Task("Learn Spring Boot"));
            repository.save(new Task("Build an API"));
            repository.save(new Task("Take over the world"));
            System.out.println("Sample tasks loaded!");
        };
    }
}
