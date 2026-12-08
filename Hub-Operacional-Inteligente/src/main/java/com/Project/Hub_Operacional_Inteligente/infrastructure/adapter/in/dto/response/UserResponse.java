package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response;

import lombok.Getter;
import java.time.LocalDate;
import java.util.UUID;

@Getter
public class UserResponse {
    private UUID userId;
    private String userName;
    private String email;
    private String cellPhone;
    private Boolean isActive;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
