package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;
import lombok.Getter;

import java.util.UUID;

@Getter
public class UserUpdateRequest {
    private UUID userId;
    private String userName;
    //ver password_hash depois
    private String email;
    private String cellPhone;
    private Boolean isActive;
}
