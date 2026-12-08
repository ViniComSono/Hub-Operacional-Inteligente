package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
public class TaskUpdateRequest {
    private UUID taskId;
    private String taskName;
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    private LocalDate dueDate;
    private TaskStatus status;
    private TaskPriority priority;
    private Boolean isActive;

    private UUID userId;
}
