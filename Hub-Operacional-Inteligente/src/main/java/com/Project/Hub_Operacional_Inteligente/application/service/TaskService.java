package com.Project.Hub_Operacional_Inteligente.application.service;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import com.Project.Hub_Operacional_Inteligente.domain.service.TaskStatusUpdateService;
import com.Project.Hub_Operacional_Inteligente.domain.service.TaskValidator;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.TaskCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.TaskUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskSummaryResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskStatisticsResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers.TaskWebMapper;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.TaskRepository;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
@Transactional
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskWebMapper taskWebMapper;
    private final TaskValidator taskValidator;
    private final TaskStatusUpdateService taskStatusUpdateService;

    public TaskResponse findByTaskId(UUID taskId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));
        taskStatusUpdateService.updateTask(task);
        taskRepository.save(task);
        return taskWebMapper.toResponse(task);
    }

    public TaskStatisticsResponse findTaskStatisticsById(UUID taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));
        taskStatusUpdateService.updateTask(task);
        taskRepository.save(task);

        return TaskStatisticsResponse.builder()
                .taskId(task.getTaskId())
                .taskName(task.getTaskName())
                .description(task.getDescription())
                .dueDate(task.getDueDate())
                .priority(task.getPriority())
                .status(task.getStatus())
                .isActive(task.getIsActive())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .subTaskCount(taskValidator.subTaskCount(task))
                .doneSubTaskCount(taskValidator.doneSubTaskCount(task))
                .openSubTaskCount(taskValidator.openSubTaskCount(task))
                .lateSubTaskCount(taskValidator.lateSubTaskCount(task))
                .build();
    }

    public List<TaskSummaryResponse> findByTaskNameContainingIgnoreCase(String taskName) {
        List<Task> tasks = taskRepository.findByTaskNameContainingIgnoreCase(taskName);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this name.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskResponse> findByTaskName(String taskName) {
        List<Task> tasks = taskRepository.findByTaskNameIgnoreCase(taskName);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this name.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseList(tasks);
    }

    public List<TaskSummaryResponse> findByUserId(UUID userId) {
        List<Task> tasks = taskRepository.findByUserUserId(userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this user ID.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByDescriptionContainingIgnoreCase(String description) {
        List<Task> tasks = taskRepository.findByDescriptionContainingIgnoreCase(description);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this description.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByDescriptionContainingIgnoreCaseAndUserUserId(String description, UUID userId) {
        List<Task> tasks = taskRepository.findByDescriptionContainingIgnoreCaseAndUserUserId(description, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this description.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByDueDate(LocalDate dueDate) {
        List<Task> tasks = taskRepository.findByDueDate(dueDate);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this due date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByDueDateAndUserUserId(LocalDate dueDate, UUID userId) {
        List<Task> tasks = taskRepository.findByDueDateAndUserUserId(dueDate, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this due date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByPriority(TaskPriority priority) {
        List<Task> tasks = taskRepository.findByPriority(priority);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this priority.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByPriorityAndUserUserId(TaskPriority priority, UUID userId) {
        List<Task> tasks = taskRepository.findByPriorityAndUserUserId(priority, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this priority.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    //infelizmente vai retornar valores desatualizados, até eu pensar em algo que não precise atualizar todos os registros do banco.
    public List<TaskSummaryResponse> findByStatus(TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatus(status);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this status.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByStatusAndUserUserId(TaskStatus status, UUID userId) {
        List<Task> tasks = taskRepository.findByStatusAndUserUserId(status, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this status.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        tasks = tasks.stream().filter(task -> task.getStatus() == status).toList();
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskResponse> findByIsActive(Boolean isActive) {
        List<Task> tasks = taskRepository.findByIsActive(isActive);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this active status.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseList(tasks);
    }

    public List<TaskResponse> findByIsActiveAndUserUserId(Boolean isActive, UUID userId) {
        List<Task> tasks = taskRepository.findByIsActiveAndUserUserId(isActive, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this active status.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseList(tasks);
    }

    public List<TaskSummaryResponse> findByCreatedAt(LocalDate createdAt) {
        List<Task> tasks = taskRepository.findByCreatedAt(createdAt);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this creation date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByCreatedAtAndUserUserId(LocalDate createdAt, UUID userId) {
        List<Task> tasks = taskRepository.findByCreatedAtAndUserUserId(createdAt, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this creation date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByUpdatedAt(LocalDate updatedAt) {
        List<Task> tasks = taskRepository.findByUpdatedAt(updatedAt);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this update date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public List<TaskSummaryResponse> findByUpdatedAtAndUserUserId(LocalDate updatedAt, UUID userId) {
        List<Task> tasks = taskRepository.findByUpdatedAtAndUserUserId(updatedAt, userId);
        if(tasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found for this user with this update date.");
        tasks.forEach(taskStatusUpdateService::updateTask);
        taskRepository.saveAll(tasks);
        return taskWebMapper.toResponseListSummary(tasks);
    }

    public TaskResponse createTask(TaskCreateRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));

        List<Task> tasksWithSameName =  taskRepository.findByUserUserIdAndTaskName(request.getUserId(), request.getTaskName());
        if (!tasksWithSameName.isEmpty())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A Task with this name already exists for this user.");

        Task newTask = taskWebMapper.toEntity(request);
        newTask.setUser(user);
        taskStatusUpdateService.updateTask(newTask);
        taskValidator.validatePriority(newTask);
        return taskWebMapper.toResponse(taskRepository.save(newTask));
    }

    public TaskResponse updateTask(TaskUpdateRequest request) {
        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));
        if(request.getUserId() != null){
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No user found with this ID."));
            task.setUser(user);
        }

        task.setTaskName(request.getTaskName());
        task.setDescription(request.getDescription());
        task.setDueDate(request.getDueDate());
        task.setPriority(request.getPriority());
        taskStatusUpdateService.updateTask(task);
        taskValidator.validatePriority(task);
        return taskWebMapper.toResponse(taskRepository.save(task));
    }

    public void activeTask(UUID taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));

        if (task.getIsActive())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Task is already active in the system.");
        task.setIsActive(true);
        taskStatusUpdateService.updateTask(task);
        taskRepository.save(task);
    }

    public void inactiveTask(UUID taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));

        if (!task.getIsActive())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Task is already inactive in the system.");
        task.setIsActive(false);
        taskStatusUpdateService.updateTask(task);
        taskRepository.save(task);
    }
}
