package com.example.taskmanager.repository;

import com.example.taskmanager.model.entity.Task;
import com.example.taskmanager.model.entity.Task.TaskPriority;
import com.example.taskmanager.model.entity.Task.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Task Repository - Data Access Layer
 *
 * LAYER 3: REPOSITORY LAYER
 * - Handles all database operations (similar to TypeORM Repository in NestJS)
 * - Extends JpaRepository which provides CRUD methods out of the box
 * - Can define custom query methods
 *
 * JpaRepository provides these methods automatically:
 * - save(), findById(), findAll(), deleteById(), count(), etc.
 *
 * Spring Data JPA generates implementations automatically!
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Method name query - Spring generates the SQL automatically
     * Finds tasks by status
     */
    List<Task> findByStatus(TaskStatus status);

    /**
     * Finds tasks by priority
     */
    List<Task> findByPriority(TaskPriority priority);

    /**
     * Finds tasks by status and priority
     */
    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);

    /**
     * Finds tasks with title containing a keyword (case-insensitive)
     */
    List<Task> findByTitleContainingIgnoreCase(String keyword);

    /**
     * Finds tasks due before a specific date
     */
    List<Task> findByDueDateBefore(LocalDateTime date);

    /**
     * Finds tasks due between two dates
     */
    List<Task> findByDueDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Custom JPQL query - More complex queries
     * Finds overdue incomplete tasks
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < :now AND t.status != 'COMPLETED' AND t.status != 'CANCELLED'")
    List<Task> findOverdueTasks(@Param("now") LocalDateTime now);

    /**
     * Counts tasks by status
     */
    long countByStatus(TaskStatus status);

    /**
     * Checks if a task exists with a specific title (case-insensitive)
     */
    boolean existsByTitleIgnoreCase(String title);
}
