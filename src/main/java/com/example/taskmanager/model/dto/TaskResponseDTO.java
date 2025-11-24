package com.example.taskmanager.model.dto;

import com.example.taskmanager.model.entity.Task;
import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Task Response DTO - Used for returning task data to clients
 *
 * - Defines the structure of outgoing responses
 * - Hides internal entity details from API consumers
 * - Can be customized independently from the entity
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Static factory method to convert Entity to DTO
     * Similar to mapping/transformation in NestJS
     */
    public static TaskResponseDTO fromEntity(Task task) {
        return new TaskResponseDTO(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getPriority(),
            task.getDueDate(),
            task.getCreatedAt(),
            task.getUpdatedAt()
        );
    }
}
