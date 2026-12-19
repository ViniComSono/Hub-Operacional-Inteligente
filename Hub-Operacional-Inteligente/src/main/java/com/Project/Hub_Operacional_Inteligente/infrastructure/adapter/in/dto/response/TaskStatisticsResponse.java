package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Builder
public class TaskStatisticsResponse {
    private UUID taskId;
    private String taskName;
    private String description;
    private LocalDate dueDate;
    private TaskPriority priority;
    private TaskStatus status;
    private Boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private int subTaskCount;
    private int doneSubTaskCount;
    private int openSubTaskCount;
    private int lateSubTaskCount;
}
