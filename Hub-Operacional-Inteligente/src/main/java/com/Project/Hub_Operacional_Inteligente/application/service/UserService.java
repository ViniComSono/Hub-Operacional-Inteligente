package com.Project.Hub_Operacional_Inteligente.application.service;

import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import com.Project.Hub_Operacional_Inteligente.domain.service.TaskStatusUpdateService;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.UserResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.UserStatisticsResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers.UserWebMapper;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.TaskRepository;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.UserRepository;
import com.Project.Hub_Operacional_Inteligente.domain.service.UserValidator;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserWebMapper userWebMapper;
    private final UserValidator userValidator;
    private final TaskRepository taskRepository;
    private final TaskStatusUpdateService taskStatusUpdateService;

    public UserResponse findByUserId(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));
        return userWebMapper.toResponse(user);
    }

    @Transactional
    public UserStatisticsResponse findUserStatisticsById(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));
        taskRepository.findByUserUserId(userId).forEach(taskStatusUpdateService::updateTask);

        return UserStatisticsResponse.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .cellPhone(user.getCellPhone())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .activeTaskCount(userValidator.countActiveTasks(user))
                .inactiveTaskCount(userValidator.countInactiveTasks(user))
                .pendingTaskCount(userValidator.countPendingTasks(user))
                .inProgressTaskCount(userValidator.countInProgressTasks(user))
                .completedTaskCount(userValidator.countCompletedTasks(user))
                .overdueTaskCount(userValidator.countOverdueTasks(user))
                .cancelledTaskCount(userValidator.countCancelledTasks(user))
                .build();
    }

    public List<UserResponse> findByUserNameContainingIgnoreCase(String userName) {
        List<User> users = userRepository.findByUserNameContainingIgnoreCase(userName);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this name.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByUserName(String userName) {
        User user = userRepository.findByUserNameIgnoreCase(userName);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this name.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByEmailContainingIgnoreCase(String email) {
        List<User> users = userRepository.findByEmailContainingIgnoreCase(email);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this email.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByEmailIgnoreCase(String email) {
        User user = userRepository.findByEmailIgnoreCase(email);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this email.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByCellPhoneContainingIgnoreCase(String cellPhone) {
        List<User> users = userRepository.findByCellPhoneContainingIgnoreCase(cellPhone);
        if (users.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this phone number.");

        return userWebMapper.toResponseList(users);
    }

    public UserResponse findByCellPhoneIgnoreCase(String cellPhone) {
        User user = userRepository.findByCellPhoneIgnoreCase(cellPhone);
        if (Objects.isNull(user))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this phone number.");

        return userWebMapper.toResponse(user);
    }

    public List<UserResponse> findByIsActive(Boolean isActive) {
        List<User> users = userRepository.findByIsActive(isActive);
        if (users.isEmpty()) {
            String message = Boolean.TRUE.equals(isActive)
                    ? "No active user found in the system."
                    : "No inactive user found in the system.";
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, message);
        }
        return userWebMapper.toResponseList(users);
    }

    public UserResponse createUser(UserCreateRequest request) {
        userValidator.validateUserName(request.getUserName(), userRepository.existsByUserName(request.getUserName()));
        userValidator.validateEmail(request.getEmail(), userRepository.existsByEmail(request.getEmail()));
        userValidator.validateCellPhone(request.getCellPhone(), userRepository.existsByCellPhone(request.getCellPhone()));

        User newUser = userWebMapper.toEntityCreated(request);
        return userWebMapper.toResponse(userRepository.save(newUser));
    }

    public UserResponse updateUser(UserUpdateRequest request) {
        User originUser = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));

        userValidator.validateUserName(originUser.getUserName(), request.getUserName(), userRepository.existsByUserName(request.getUserName()));
        userValidator.validateEmail(originUser.getEmail(), request.getEmail(), userRepository.existsByEmail(request.getEmail()));
        userValidator.validateCellPhone(originUser.getCellPhone(), request.getCellPhone(), userRepository.existsByCellPhone(request.getCellPhone()));

        originUser.setUserName(request.getUserName());
        originUser.setEmail(request.getEmail());
        originUser.setCellPhone(request.getCellPhone());
        originUser.setIsActive(request.getIsActive());
        return userWebMapper.toResponse(userRepository.save(originUser));
    }

    public void activeUser(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));

        if (Boolean.TRUE.equals(user.getIsActive()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User is already active in the system.");

        user.setIsActive(true);
        userRepository.save(user);
    }

    public void inactiveUser(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));

        if (Boolean.FALSE.equals(user.getIsActive()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User is already inactive in the system.");

        user.setIsActive(false);
        userRepository.save(user);
    }
}