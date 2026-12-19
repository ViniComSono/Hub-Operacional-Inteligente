package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response;

import com.Project.Hub_Operacional_Inteligente.domain.enums.SubTaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
public class SubTaskResponse {
    private UUID subTaskId;
    private String subTaskName;
    private String description;
    private UUID taskId;
    private LocalDate dueDate;
    private TaskPriority priority;
    private SubTaskStatus status;
    private Boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
