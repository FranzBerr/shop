package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.dto.AddressDto;
import bcs.com.shop.users.dto.AddressRequest;
import bcs.com.shop.users.dto.AddressResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AddressMapper {
    // Entity -> Dto
    AddressDto toDto(Address address);

    // Entity -> Response
    AddressResponse toResponse(Address address);


    // Request -> Entity (Create)
    @Mapping(target = "id", ignore = true)
    Address toEntity(AddressRequest request);

    // Request -> Entity (Update)

    // PARTIAL UPDATE (Null‑Ignore)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateAddressFromRequest(AddressRequest request, @MappingTarget Address entity);
}
