package com.example.taskmanager.model.dto;

import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Task Request DTO - Used for creating and updating tasks
 *
 * LAYER 2: DTO (Data Transfer Object) LAYER
 * - Defines the structure of incoming requests
 * - Contains validation rules (similar to class-validator in NestJS)
 * - Separates API contract from database entity
 *
 * Validation annotations:
 * @NotBlank - field cannot be null or empty
 * @NotNull - field cannot be null
 * @Size - restricts string length
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    @NotNull(message = "Status is required")
    private TaskStatus status;

    @NotNull(message = "Priority is required")
    private TaskPriority priority;

    private LocalDateTime dueDate;
}
