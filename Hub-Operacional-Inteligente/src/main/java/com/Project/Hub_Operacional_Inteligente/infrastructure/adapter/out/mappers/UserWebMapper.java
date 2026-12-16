package com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.out.mappers;

import com.Project.Hub_Operacional_Inteligente.domain.model.User;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserCreateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.request.UserUpdateRequest;
import com.Project.Hub_Operacional_Inteligente.infrastructure.adapter.in.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserWebMapper {

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toEntityCreated(UserCreateRequest request);

    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User ToEntityUpdated(UserUpdateRequest request);

    UserResponse toResponse(User user);
    List<UserResponse> toResponseList(Collection<User> user);
}
