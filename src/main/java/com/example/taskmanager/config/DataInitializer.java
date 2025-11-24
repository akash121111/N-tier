package com.example.taskmanager.config;

import com.example.taskmanager.model.entity.Task;
import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * Data Initializer
 *
 * Populates the database with sample data on application startup
 * Similar to seeding in NestJS
 *
 * This runs only if the database is empty
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final TaskRepository taskRepository;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            if (taskRepository.count() == 0) {
                log.info("Database is empty. Initializing with sample data...");

                Task task1 = new Task();
                task1.setTitle("Learn Spring Boot");
                task1.setDescription("Complete Spring Boot tutorial and build a sample application");
                task1.setStatus(TaskStatus.IN_PROGRESS);
                task1.setPriority(TaskPriority.HIGH);
                task1.setDueDate(LocalDateTime.now().plusDays(7));

                Task task2 = new Task();
                task2.setTitle("Code Review");
                task2.setDescription("Review pull requests from team members");
                task2.setStatus(TaskStatus.TODO);
                task2.setPriority(TaskPriority.MEDIUM);
                task2.setDueDate(LocalDateTime.now().plusDays(2));

                Task task3 = new Task();
                task3.setTitle("Update Documentation");
                task3.setDescription("Update API documentation with latest changes");
                task3.setStatus(TaskStatus.TODO);
                task3.setPriority(TaskPriority.LOW);
                task3.setDueDate(LocalDateTime.now().plusDays(10));

                Task task4 = new Task();
                task4.setTitle("Fix Bug #123");
                task4.setDescription("Fix critical authentication bug");
                task4.setStatus(TaskStatus.COMPLETED);
                task4.setPriority(TaskPriority.URGENT);
                task4.setDueDate(LocalDateTime.now().minusDays(1));

                taskRepository.save(task1);
                taskRepository.save(task2);
                taskRepository.save(task3);
                taskRepository.save(task4);

                log.info("Sample data initialized successfully. {} tasks created.", taskRepository.count());
            } else {
                log.info("Database already contains data. Skipping initialization.");
            }
        };
    }
}
