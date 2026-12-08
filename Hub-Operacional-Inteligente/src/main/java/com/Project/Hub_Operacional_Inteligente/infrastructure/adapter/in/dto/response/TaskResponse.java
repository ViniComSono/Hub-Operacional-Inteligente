package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import lombok.Getter;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Getter
public class TaskResponse {
    private UUID taskId;
    private String taskName;
    private String description;
    private UUID  userId;
    List<UUID> subTaskIds;
    private LocalDate dueDate;
    private TaskPriority priority;
    private TaskStatus status;
    private Boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
