package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response;

import lombok.Builder;
import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Builder
public class UserStatisticsResponse {
    private UUID userId;
    private String userName;
    private String email;
    private String cellPhone;
    private Boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private int activeTaskCount;
    private int inactiveTaskCount;
    private int pendingTaskCount;
    private int inProgressTaskCount;
    private int completedTaskCount;
    private int overdueTaskCount;
    private int cancelledTaskCount;
}
