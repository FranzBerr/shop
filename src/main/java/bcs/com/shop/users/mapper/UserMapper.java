package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.dto.UserResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = { bcs.com.shop.users.mapper.AddressMapper.class })
public interface UserMapper {

    // CREATE: Request → Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "role", ignore = true) // falls UserRequest kein role hat, server setzt CUSTOMER
    User toEntity(UserRequest request);

    // ENTITY → RESPONSE
    UserResponse toResponse(User user);

    // PARTIAL UPDATE (Null‑Ignore)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "role", ignore = true)
    void updateUserFromRequest(UserRequest request, @MappingTarget User entity);
}
