package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;

import lombok.Getter;

@Getter
public class UserCreateRequest {
    private String userName;
    //ver password_hash depois
    private String email;
    private String cellPhone;
    private Boolean isActive;
}
