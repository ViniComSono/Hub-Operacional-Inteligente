package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface SubTaskRepository extends JpaRepository<SubTask, UUID> {
    SubTask findBySubTaskNameIgnoreCase(String subTaskName);
    List<SubTask> findBySubTaskNameContainingIgnoreCase(String subTaskName);

    SubTask findBySubTaskNameIgnoreCaseAndTaskTaskId(String subTaskName, UUID taskId);
    List<SubTask> findBySubTaskNameContainingIgnoreCaseAndTaskTaskId(String subTaskName, UUID taskId);

    List<SubTask> findByDescriptionContainingIgnoreCase(String description);
    List<SubTask> findByDescriptionContainingIgnoreCaseAndTaskTaskId(String description, UUID taskId);

    List<SubTask> findByTaskTaskId(UUID taskId);
    List<SubTask> findByTaskTaskIdIn(List<UUID> taskIds);

    List<SubTask> findByDueDate(LocalDate dueDate);
    List<SubTask> findByDueDateAndTaskTaskId(LocalDate dueDate, UUID taskId);

    List<SubTask> findByPriority(TaskPriority priority);
    List<SubTask> findByStatus(TaskStatus status);

    List<SubTask> findByPriorityAndTaskTaskId(TaskPriority priority, UUID taskId);
    List<SubTask> findByStatusAndTaskTaskId(TaskStatus status, UUID taskId);

    List<SubTask> findByIsActive(Boolean isActive);
    List<SubTask> findByIsActiveAndTaskTaskId(Boolean isActive, UUID taskId);

    List<SubTask> findByCreatedAt(LocalDate createdAt);
    List<SubTask> findByUpdatedAt(LocalDate updatedAt);

    List<SubTask> findByCreatedAtAndTaskTaskId(LocalDate createdAt, UUID taskId);
    List<SubTask> findByUpdatedAtAndTaskTaskId(LocalDate updatedAt, UUID taskId);
}
