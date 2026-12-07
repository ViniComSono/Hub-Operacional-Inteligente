package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    Task findByTaskNameIgnoreCase(String taskName);
    List<Task> findByTaskNameContainingIgnoreCase(String taskName);

    Task findByUser(User user);

    List<Task> findByDescriptionContainingIgnoreCase(String description);

    List<Task> findByDueDate(LocalDate dueDate);

    List<Task> findByPriority(TaskPriority priority);
    List<Task> findByStatus(TaskStatus status);

    Task findByIsActive(Boolean isActive);

    List<Task> findByCreatedAt(LocalDate createdAt);
    List<Task> findByUpdatedAt(LocalDate updatedAt);
}
