package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import java.util.UUID;

@Getter
public class UserUpdateRequest {
    @NotNull
    private UUID userId;
    @NotBlank
    private String userName;
    //ver password_hash depois
    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String cellPhone;
    @NotNull
    private Boolean isActive;
}
