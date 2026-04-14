package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.dto.AddressRequest;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.assertj.core.api.Assertions.assertThat;

class AddressMapperTest {

    private final AddressMapper mapper = Mappers.getMapper(AddressMapper.class);

    @Test
    void testToEntity() {
        AddressRequest req = AddressRequest.builder()
                .street("Main St")
                .city("Munich")
                .country("Germany")
                .zipcode("80331")
                .build();

        Address entity = mapper.toEntity(req);

        assertThat(entity.getStreet()).isEqualTo("Main St");
        assertThat(entity.getCity()).isEqualTo("Munich");
        assertThat(entity.getCountry()).isEqualTo("Germany");
        assertThat(entity.getZipcode()).isEqualTo("80331");
    }

    @Test
    void testPartialUpdate() {
        Address existing = Address.builder()
                .street("Old St")
                .city("Berlin")
                .country("Germany")
                .zipcode("10115")
                .build();

        AddressRequest req = AddressRequest.builder()
                .city("Hamburg")
                .build();

        mapper.updateAddressFromRequest(req, existing);

        assertThat(existing.getStreet()).isEqualTo("Old St");
        assertThat(existing.getCity()).isEqualTo("Hamburg");
        assertThat(existing.getCountry()).isEqualTo("Germany");
        assertThat(existing.getZipcode()).isEqualTo("10115");
    }
}
