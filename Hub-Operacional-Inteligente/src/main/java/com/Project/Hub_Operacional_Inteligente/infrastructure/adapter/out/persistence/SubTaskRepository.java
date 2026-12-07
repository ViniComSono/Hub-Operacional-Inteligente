package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface SubTaskRepository extends JpaRepository<SubTask, UUID> {

    SubTask findBySubTaskNameIgnoreCase(String subTaskName);
    List<SubTask> findBySubTaskNameContainingIgnoreCase(String subTaskName);

    List<SubTask> findByDescriptionContainingIgnoreCase(String description);

    List<SubTask> findByTask(Task task);

    List<SubTask> findByDueDate(LocalDate dueDate);

    List<SubTask> findByPriority(TaskPriority priority);
    List<SubTask> findByStatus(TaskStatus status);

    List<SubTask> findByIsActive(Boolean isActive);

    List<SubTask> findByCreatedAt(LocalDate createdAt);
    List<SubTask> findByUpdatedAt(LocalDate updatedAt);
}
