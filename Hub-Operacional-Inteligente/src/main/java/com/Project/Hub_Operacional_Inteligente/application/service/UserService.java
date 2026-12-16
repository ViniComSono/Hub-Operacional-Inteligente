package com.Project.Hub_Operacional_Inteligente.application.service;

import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.UserResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers.UserWebMapper;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserWebMapper userWebMapper;

    public UserResponse findByUserId(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este ID."));
        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByUserNameContainingIgnoreCase(String userName) {
        List<User> users = userRepository.findByUserNameContainingIgnoreCase(userName);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este nome.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByUserName(String userName) {
        User user = userRepository.findByUserNameIgnoreCase(userName);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este nome.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByEmailContainingIgnoreCase(String email) {
        List<User> users = userRepository.findByEmailContainingIgnoreCase(email);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este e-mail.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByEmailIgnoreCase(String email) {
        User user = userRepository.findByEmailIgnoreCase(email);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este e-mail.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByCellPhoneContainingIgnoreCase(String cellPhone) {
        List<User> users = userRepository.findByCellPhoneContainingIgnoreCase(cellPhone);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este telefone.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByCellPhoneIgnoreCase(String cellPhone) {
        User user = userRepository.findByCellPhoneIgnoreCase(cellPhone);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este telefone.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByIsActive(Boolean isActive) {
        List<User> users = userRepository.findByIsActive(isActive);
        if (users.isEmpty()) {
            String message = Boolean.TRUE.equals(isActive)
                    ? "Nenhum usuário ativo no sistema."
                    : "Nenhum usuário inativo no sistema.";
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, message);
        }
        return userWebMapper.toResponseList(users);
    }

    public UserResponse createUser(UserCreateRequest request) {
        if (userRepository.existsByUserName(request.getUserName()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Nome de usuário já cadastrado.");

        if (userRepository.existsByEmail(request.getEmail()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado no sistema.");

        if (userRepository.existsByCellPhone(request.getCellPhone()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Número já cadastrado no sistema.");

        User newUser = userWebMapper.toEntityCreated(request);
        return userWebMapper.toResponse(userRepository.save(newUser));
    }

    public UserResponse updateUser(UserUpdateRequest request) {
        User originUser = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este ID."));

        if (!Objects.equals(originUser.getUserName(), request.getUserName()) && userRepository.existsByUserName(request.getUserName()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Nome de usuário já cadastrado.");

        if (!Objects.equals(originUser.getEmail(), request.getEmail()) && userRepository.existsByEmail(request.getEmail()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado no sistema.");

        if (!Objects.equals(originUser.getCellPhone(), request.getCellPhone()) && userRepository.existsByCellPhone(request.getCellPhone()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Número já cadastrado no sistema.");

        originUser = User.builder()
                .userName(request.getUserName())
                .email(request.getEmail())
                .cellPhone(request.getCellPhone())
                .isActive(request.getIsActive())
                .build();
        return userWebMapper.toResponse(userRepository.save(originUser));
    }

    public void activeUser(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este ID."));

        if (Boolean.TRUE.equals(user.getIsActive()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuário já está ativo no sistema.");

        user.setIsActive(true);
        userRepository.save(user);
    }

    public void inactiveUser(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum usuário possui este ID."));

        if (Boolean.FALSE.equals(user.getIsActive()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuário já está inativo no sistema.");

        user.setIsActive(false);
        userRepository.save(user);
    }
}