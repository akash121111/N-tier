package com.example.taskmanager.model.dto;

import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Task Update DTO - Used for partial updates (PATCH)
 *
 * - All fields are optional for partial updates
 * - Allows updating specific fields without requiring all data
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskUpdateDTO {

    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDateTime dueDate;
}
