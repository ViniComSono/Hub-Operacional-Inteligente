package com.Project.Hub_Operacional_Inteligente.application.service;

import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.UserResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers.UserWebMapper;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserWebMapper userWebMapper;

    private UserResponse createUser(UserCreateRequest request){
        try {
            User newUser = userWebMapper.toEntity(request);
            return userWebMapper.toResponse(userRepository.save(newUser));
        } catch (Exception e) {
            throw new RuntimeException("Error creating user", e);
        }
    }

    private UserResponse updateUser(UserUpdateRequest request){
        try{
            User updateUser = userRepository.findById(request.getUserId()).orElseThrow();
            updateUser.builder()
                    .userName(request.getUserName())
                    .email(request.getEmail())
                    .cellPhone(request.getCellPhone())
                    .isActive(request.getIsActive())
                    .build();

            return userWebMapper.toResponse(userRepository.save(updateUser));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
