package com.Project.Hub_Operacional_Inteligente.application.service;

import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskPriority;
import com.Project.Hub_Operacional_Inteligente.domain.enums.TaskStatus;
import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.domain.service.TaskStatusUpdateService;
import com.Project.Hub_Operacional_Inteligente.domain.service.SubTaskValidator;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.SubTaskCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.SubTaskUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.SubTaskResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers.SubTaskWebMapper;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.SubTaskRepository;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.persistence.TaskRepository;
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
public class SubTaskService {
    private final SubTaskRepository subTaskRepository;
    private final TaskRepository taskRepository;
    private final SubTaskWebMapper subTaskWebMapper;
    private final TaskStatusUpdateService taskStatusUpdateService;
    private final SubTaskValidator subTaskValidator;

    public SubTaskResponse findBySubTaskId(UUID subTaskId) {
        SubTask subTask = subTaskRepository.findById(subTaskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found with this ID."));
        taskStatusUpdateService.updateSubTasks(subTask);
        return subTaskWebMapper.toResponse(subTask);
    }

    public SubTaskResponse findBySubTaskName(String subTaskName) {
        SubTask subTask = subTaskRepository.findBySubTaskNameIgnoreCase(subTaskName);
        if (subTask == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found with this name.");
        taskStatusUpdateService.updateSubTasks(subTask);
        return subTaskWebMapper.toResponse(subTask);
    }

    public List<SubTaskResponse> findBySubTaskNameContainingIgnoreCase(String subTaskName) {
        List<SubTask> subTasks = subTaskRepository.findBySubTaskNameContainingIgnoreCase(subTaskName);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found containing this name.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public SubTaskResponse findBySubTaskNameAndTaskId(String subTaskName, UUID taskId) {
        SubTask subTask = subTaskRepository.findBySubTaskNameIgnoreCaseAndTaskTaskId(subTaskName, taskId);
        if (subTask == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found for this Task with this name.");
        taskStatusUpdateService.updateSubTasks(subTask);
        return subTaskWebMapper.toResponse(subTask);
    }

    public List<SubTaskResponse> findBySubTaskNameContainingIgnoreCaseAndTaskId(String subTaskName, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findBySubTaskNameContainingIgnoreCaseAndTaskTaskId(subTaskName, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found containing this name for the specified Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByTaskId(UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByTaskTaskId(taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByDescriptionContainingIgnoreCase(String description) {
        List<SubTask> subTasks = subTaskRepository.findByDescriptionContainingIgnoreCase(description);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if(subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found containing this description.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByDescriptionContainingIgnoreCaseAndTaskId(String description, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByDescriptionContainingIgnoreCaseAndTaskTaskId(description, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found containing this description for the specified Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByDueDate(LocalDate dueDate) {
        List<SubTask> subTasks = subTaskRepository.findByDueDate(dueDate);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Due Date.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByDueDateAndTaskId(LocalDate dueDate, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByDueDateAndTaskTaskId(dueDate, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Due Date and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByPriority(TaskPriority priority) {
        List<SubTask> subTasks = subTaskRepository.findByPriority(priority);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Priority.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByPriorityAndTaskId(TaskPriority priority, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByPriorityAndTaskTaskId(priority, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Priority and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByStatus(TaskStatus status) {
        List<SubTask> subTasks = subTaskRepository.findByStatus(status);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Status.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByStatusAndTaskId(TaskStatus status, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByStatusAndTaskTaskId(status, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Status and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByIsActive(Boolean isActive) {
        List<SubTask> subTasks = subTaskRepository.findByIsActive(isActive);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Active Status.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByIsActiveAndTaskId(Boolean isActive, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByIsActiveAndTaskTaskId(isActive, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Active Status and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByCreatedAt(LocalDate createdAt) {
        List<SubTask> subTasks = subTaskRepository.findByCreatedAt(createdAt);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Creation Date.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByCreatedAtAndTaskId(LocalDate createdAt, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByCreatedAtAndTaskTaskId(createdAt, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Creation Date and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByUpdatedAt(LocalDate updatedAt) {
        List<SubTask> subTasks = subTaskRepository.findByUpdatedAt(updatedAt);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Update Date.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public List<SubTaskResponse> findByUpdatedAtAndTaskId(LocalDate updatedAt, UUID taskId) {
        List<SubTask> subTasks = subTaskRepository.findByUpdatedAtAndTaskTaskId(updatedAt, taskId);
        subTasks.forEach(taskStatusUpdateService::updateSubTasks);
        if (subTasks.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTasks found for the specified Update Date and Task.");
        return subTaskWebMapper.toResponseList(subTasks);
    }

    public SubTaskResponse createSubTask(SubTaskCreateRequest request) {
        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));

        SubTask newSubTask = subTaskWebMapper.toEntity(request);
        newSubTask.setTask(task);
        taskStatusUpdateService.updateSubTasks(newSubTask);
        subTaskValidator.validatePriority(newSubTask);
        subTaskValidator.validateTask(newSubTask);
        return subTaskWebMapper.toResponse(subTaskRepository.save(newSubTask));
    }

    public SubTaskResponse updateSubTask(SubTaskUpdateRequest request) {
        SubTask subTask = subTaskRepository.findById(request.getSubTaskId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found with this ID."));

        if (request.getTaskId() != null) {
            Task task = taskRepository.findById(request.getTaskId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task found with this ID."));
            subTask.setTask(task);
        }

        subTask.setSubTaskName(request.getSubTaskName());
        subTask.setDescription(request.getDescription());
        subTask.setDueDate(request.getDueDate());
        subTask.setPriority(request.getPriority());
        subTask.setIsActive(request.getIsActive());
        taskStatusUpdateService.updateSubTasks(subTask);
        subTaskValidator.validatePriority(subTask);
        subTaskValidator.validateTask(subTask);
        return subTaskWebMapper.toResponse(subTaskRepository.save(subTask));
    }

    public void activeSubTask(UUID subTaskId) {
        SubTask subTask = subTaskRepository.findById(subTaskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found with this ID."));

        if (subTask.getIsActive())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "SubTask is already active in the system.");
        subTask.setIsActive(true);
        taskStatusUpdateService.updateSubTasks(subTask);
        subTaskRepository.save(subTask);
    }

    public void inactiveSubTask(UUID subTaskId) {
        SubTask subTask = subTaskRepository.findById(subTaskId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No SubTask found with this ID."));

        if (!subTask.getIsActive())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "SubTask is already inactive in the system.");
        subTask.setIsActive(false);
        taskStatusUpdateService.updateSubTasks(subTask);
        subTaskRepository.save(subTask);
    }

}
