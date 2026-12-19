package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
public class SubTaskUpdateRequest {
    @NotNull
    private UUID subTaskId;
    @NotBlank
    private String subTaskName;
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    @NotNull
    private LocalDate dueDate;

    private TaskPriority priority;
    @NotNull
    private Boolean isActive;
    @NotNull
    private UUID taskId;
}
