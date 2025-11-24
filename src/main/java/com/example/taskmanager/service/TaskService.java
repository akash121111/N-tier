package com.example.taskmanager.service;

import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.dto.TaskRequestDTO;
import com.example.taskmanager.model.dto.TaskResponseDTO;
import com.example.taskmanager.model.dto.TaskUpdateDTO;
import com.example.taskmanager.model.entity.Task;
import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Task Service - Business Logic Layer
 *
 * LAYER 4: SERVICE LAYER
 * - Contains all business logic (similar to Services in NestJS)
 * - Interacts with Repository layer for data access
 * - Returns DTOs to Controller layer
 * - Transaction management handled here
 *
 * @Service - Marks this as a Spring service component
 * @RequiredArgsConstructor - Lombok generates constructor for final fields (Dependency Injection)
 * @Slf4j - Lombok generates logger instance
 * @Transactional - Manages database transactions
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService {

    private final TaskRepository taskRepository;

    /**
     * Create a new task
     */
    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        log.info("Creating new task with title: {}", requestDTO.getTitle());

        Task task = new Task();
        task.setTitle(requestDTO.getTitle());
        task.setDescription(requestDTO.getDescription());
        task.setStatus(requestDTO.getStatus());
        task.setPriority(requestDTO.getPriority());
        task.setDueDate(requestDTO.getDueDate());

        Task savedTask = taskRepository.save(task);
        log.info("Task created successfully with id: {}", savedTask.getId());

        return TaskResponseDTO.fromEntity(savedTask);
    }

    /**
     * Get task by ID
     */
    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Long id) {
        log.info("Fetching task with id: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        return TaskResponseDTO.fromEntity(task);
    }

    /**
     * Get all tasks
     */
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks() {
        log.info("Fetching all tasks");

        return taskRepository.findAll()
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Update task (full update)
     */
    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO) {
        log.info("Updating task with id: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        task.setTitle(requestDTO.getTitle());
        task.setDescription(requestDTO.getDescription());
        task.setStatus(requestDTO.getStatus());
        task.setPriority(requestDTO.getPriority());
        task.setDueDate(requestDTO.getDueDate());

        Task updatedTask = taskRepository.save(task);
        log.info("Task updated successfully with id: {}", updatedTask.getId());

        return TaskResponseDTO.fromEntity(updatedTask);
    }

    /**
     * Partial update task (only update provided fields)
     */
    @Transactional
    public TaskResponseDTO patchTask(Long id, TaskUpdateDTO updateDTO) {
        log.info("Partially updating task with id: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task", id));

        if (updateDTO.getTitle() != null) {
            task.setTitle(updateDTO.getTitle());
        }
        if (updateDTO.getDescription() != null) {
            task.setDescription(updateDTO.getDescription());
        }
        if (updateDTO.getStatus() != null) {
            task.setStatus(updateDTO.getStatus());
        }
        if (updateDTO.getPriority() != null) {
            task.setPriority(updateDTO.getPriority());
        }
        if (updateDTO.getDueDate() != null) {
            task.setDueDate(updateDTO.getDueDate());
        }

        Task updatedTask = taskRepository.save(task);
        log.info("Task partially updated successfully with id: {}", updatedTask.getId());

        return TaskResponseDTO.fromEntity(updatedTask);
    }

    /**
     * Delete task
     */
    @Transactional
    public void deleteTask(Long id) {
        log.info("Deleting task with id: {}", id);

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task", id);
        }

        taskRepository.deleteById(id);
        log.info("Task deleted successfully with id: {}", id);
    }

    /**
     * Get tasks by status
     */
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByStatus(TaskStatus status) {
        log.info("Fetching tasks with status: {}", status);

        return taskRepository.findByStatus(status)
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get tasks by priority
     */
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByPriority(TaskPriority priority) {
        log.info("Fetching tasks with priority: {}", priority);

        return taskRepository.findByPriority(priority)
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Search tasks by title
     */
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> searchTasks(String keyword) {
        log.info("Searching tasks with keyword: {}", keyword);

        return taskRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get overdue tasks
     */
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getOverdueTasks() {
        log.info("Fetching overdue tasks");

        return taskRepository.findOverdueTasks(LocalDateTime.now())
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get task statistics
     */
    @Transactional(readOnly = true)
    public TaskStatistics getStatistics() {
        log.info("Calculating task statistics");

        long total = taskRepository.count();
        long todo = taskRepository.countByStatus(TaskStatus.TODO);
        long inProgress = taskRepository.countByStatus(TaskStatus.IN_PROGRESS);
        long completed = taskRepository.countByStatus(TaskStatus.COMPLETED);
        long cancelled = taskRepository.countByStatus(TaskStatus.CANCELLED);

        return new TaskStatistics(total, todo, inProgress, completed, cancelled);
    }

    /**
     * Inner class for statistics response
     */
    public record TaskStatistics(
        long total,
        long todo,
        long inProgress,
        long completed,
        long cancelled
    ) {}
}
