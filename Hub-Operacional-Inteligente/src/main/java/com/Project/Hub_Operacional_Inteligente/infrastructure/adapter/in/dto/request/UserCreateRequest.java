package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class UserCreateRequest {
    @NotBlank
    private String userName;
    //ver password_hash depois
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String cellPhone;
    @NotNull
    private Boolean isActive;
}
