package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers;

import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.TaskCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskWebMapper {
    @BeanMapping(ignoreUnmappedSourceProperties = "userId")
    @Mapping(target = "taskId", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "subTasks", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskCreateRequest request);

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "subTasks.subTaskId", target = "subTasks")
    TaskResponse toResponse(Task task);

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(target = "subTasks", ignore = true)
    TaskResponse toResponseSummary(Task task);
}
