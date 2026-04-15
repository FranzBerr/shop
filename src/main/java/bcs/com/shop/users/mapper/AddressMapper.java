package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.dto.AddressRequest;
import bcs.com.shop.users.dto.AddressResponse;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface AddressMapper {

    // ======================================================
    // CREATE: DTO → Entity
    // ======================================================
    @Mapping(target = "id", ignore = true)
    Address toEntity(AddressRequest request);

    // ======================================================
    // READ: Entity → DTO
    // ======================================================
    AddressResponse toResponse(Address address);

    // ======================================================
    // UPDATE (PUT/PATCH)
    // ======================================================
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget Address entity, AddressRequest request);
}
