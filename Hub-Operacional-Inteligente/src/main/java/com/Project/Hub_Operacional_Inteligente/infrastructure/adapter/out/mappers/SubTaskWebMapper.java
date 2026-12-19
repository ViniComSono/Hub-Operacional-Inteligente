package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers;

import com.Project.Hub_Operacional_Inteligente.domain.model.SubTask;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.SubTaskCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.SubTaskResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface SubTaskWebMapper {
    @Mapping(target = "subTaskId", ignore = true)
    @Mapping(target = "task", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    SubTask toEntity(SubTaskCreateRequest request);

    @Mapping(source = "task.taskId", target = "taskId")
    SubTaskResponse toResponse(SubTask subTask);

    @Mapping(source = "task.taskId", target = "taskId")
    List<SubTaskResponse> toResponseList(List<SubTask> subTasks);
}
