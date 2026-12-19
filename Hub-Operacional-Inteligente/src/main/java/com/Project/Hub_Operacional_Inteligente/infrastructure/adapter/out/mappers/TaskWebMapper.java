package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers;

import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.domain.model.Task;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.TaskCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskResponse;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.TaskSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface TaskWebMapper {
    @Mapping(target = "taskId", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "subTasks", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskCreateRequest request);

    @Named("convertSubTaskEntityToId")
    default List<UUID> convertSubTaskEntityToId(Collection<SubTask> subTaskCollection){
        if(subTaskCollection.isEmpty())
            return List.of();
        else
            return subTaskCollection.stream().map(SubTask ::getSubTaskId).toList();
    }

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "subTasks", target = "subTaskIds", qualifiedByName = "convertSubTaskEntityToId")
    TaskResponse toResponse(Task task);

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "subTasks", target = "subTaskIds", qualifiedByName = "convertSubTaskEntityToId")
    List<TaskResponse> toResponseList(List<Task> task);


    @Mapping(source = "user.userId", target = "userId")
    TaskSummaryResponse toResponseSummary(Task task);

    @Mapping(source = "user.userId", target = "userId")
    List<TaskSummaryResponse> toResponseListSummary(List<Task> task);
}
