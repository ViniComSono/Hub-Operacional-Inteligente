package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
public class SubTaskUpdateRequest {
    private UUID subTaskId;
    private String subTaskName;
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    private LocalDate dueDate;
    private TaskPriority priority;
    private Boolean isActive;

    private UUID taskId;
}
