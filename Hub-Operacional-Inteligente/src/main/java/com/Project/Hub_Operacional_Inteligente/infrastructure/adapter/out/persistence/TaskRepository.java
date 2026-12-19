package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByTaskNameIgnoreCase(String taskName);
    List<Task> findByTaskNameContainingIgnoreCase(String taskName);

    List<Task> findByUserUserId(UUID userId);
    List<Task> findByUserUserIdAndTaskName(UUID userId, String taskName);

    List<Task> findByDescriptionContainingIgnoreCase(String description);
    List<Task> findByDescriptionContainingIgnoreCaseAndUserUserId(String description, UUID userId);

    List<Task> findByDueDate(LocalDate dueDate);
    List<Task> findByDueDateAndUserUserId(LocalDate dueDate, UUID userId);

    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByPriorityAndUserUserId(TaskPriority priority, UUID userId);
    List<Task> findByStatusAndUserUserId(TaskStatus status, UUID userId);

    List<Task> findByIsActive(Boolean isActive);
    List<Task> findByIsActiveAndUserUserId(Boolean isActive, UUID userId);

    List<Task> findByCreatedAt(LocalDate createdAt);
    List<Task> findByUpdatedAt(LocalDate updatedAt);
    List<Task> findByCreatedAtAndUserUserId(LocalDate createdAt, UUID userId);
    List<Task> findByUpdatedAtAndUserUserId(LocalDate updatedAt, UUID userId);
}
