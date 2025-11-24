package com.example.taskmanager.controller;

import com.example.taskmanager.model.dto.TaskRequestDTO;
import com.example.taskmanager.model.dto.TaskResponseDTO;
import com.example.taskmanager.model.dto.TaskUpdateDTO;
import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import com.example.taskmanager.service.TaskService;
import com.example.taskmanager.service.TaskService.TaskStatistics;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Task Controller - Presentation/API Layer
 *
 * LAYER 5: CONTROLLER LAYER (Presentation Layer)
 * - Handles HTTP requests and responses (similar to Controllers in NestJS)
 * - Defines REST API endpoints
 * - Delegates business logic to Service layer
 * - Validates input using DTOs
 *
 * @RestController - Combines @Controller and @ResponseBody
 * @RequestMapping - Base path for all endpoints in this controller
 * @RequiredArgsConstructor - Lombok generates constructor for DI
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    /**
     * CREATE - POST /api/tasks
     * Creates a new task
     */
    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO response = taskService.createTask(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * READ - GET /api/tasks/{id}
     * Gets a task by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        TaskResponseDTO response = taskService.getTaskById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * READ - GET /api/tasks
     * Gets all tasks
     */
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {
        List<TaskResponseDTO> response = taskService.getAllTasks();
        return ResponseEntity.ok(response);
    }

    /**
     * UPDATE - PUT /api/tasks/{id}
     * Full update of a task
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO response = taskService.updateTask(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * UPDATE - PATCH /api/tasks/{id}
     * Partial update of a task
     */
    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> patchTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskUpdateDTO updateDTO) {
        TaskResponseDTO response = taskService.patchTask(id, updateDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * DELETE - DELETE /api/tasks/{id}
     * Deletes a task
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * READ - GET /api/tasks/status/{status}
     * Gets tasks by status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByStatus(@PathVariable TaskStatus status) {
        List<TaskResponseDTO> response = taskService.getTasksByStatus(status);
        return ResponseEntity.ok(response);
    }

    /**
     * READ - GET /api/tasks/priority/{priority}
     * Gets tasks by priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByPriority(@PathVariable TaskPriority priority) {
        List<TaskResponseDTO> response = taskService.getTasksByPriority(priority);
        return ResponseEntity.ok(response);
    }

    /**
     * READ - GET /api/tasks/search?keyword={keyword}
     * Searches tasks by title
     */
    @GetMapping("/search")
    public ResponseEntity<List<TaskResponseDTO>> searchTasks(@RequestParam String keyword) {
        List<TaskResponseDTO> response = taskService.searchTasks(keyword);
        return ResponseEntity.ok(response);
    }

    /**
     * READ - GET /api/tasks/overdue
     * Gets all overdue tasks
     */
    @GetMapping("/overdue")
    public ResponseEntity<List<TaskResponseDTO>> getOverdueTasks() {
        List<TaskResponseDTO> response = taskService.getOverdueTasks();
        return ResponseEntity.ok(response);
    }

    /**
     * READ - GET /api/tasks/statistics
     * Gets task statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<TaskStatistics> getStatistics() {
        TaskStatistics response = taskService.getStatistics();
        return ResponseEntity.ok(response);
    }
}
