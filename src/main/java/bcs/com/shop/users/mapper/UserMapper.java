package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.UserCreateRequest;
import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.dto.UserResponse;
import bcs.com.shop.users.dto.UserUpdateRequest;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        uses = { AddressMapper.class },
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {

    // ======================================================
    // CREATE: CREATE: UserCreateRequest → User
    // ======================================================
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toEntity(UserCreateRequest request);

    // ======================================================
    // READ: Entity → DTO
    // ======================================================
    UserResponse toResponse(User user);

    // ======================================================
    // UPDATE (PUT): UserUpdateRequest → User (nur nicht-null Felder)
    // ======================================================

    // UPDATE (PUT/PATCH)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(UserUpdateRequest request, @MappingTarget User entity);

//    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//    @Mapping(target = "role",
//            expression = "java(request.role() != null ? UserRole.valueOf(request.role()) : user.getRole())")
//    void updateEntityFromRequest(UserUpdateRequest request, @MappingTarget User user);

//    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
//    void updateEntity(@MappingTarget User entity, UserRequest request);

    // ======================================================
    // PATCH (partial update)
    // ======================================================
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
    void patchEntity(@MappingTarget User entity, UserRequest request);
}
