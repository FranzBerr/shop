package bcs.com.shop.users.mapper;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.dto.AddressRequest;
import bcs.com.shop.users.dto.AddressResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.assertj.core.api.Assertions.assertThat;

class AddressMapperTest {

    private AddressMapper mapper;

    @BeforeEach
    void setup() {
        mapper = Mappers.getMapper(AddressMapper.class);
    }

    // ======================================================
    // ENTITY → RESPONSE
    // ======================================================
    @Test
    void testToResponse() {
        Address entity = new Address();
        entity.setId(1L);
        entity.setStreet("Hauptstr. 1");
        entity.setCity("München");
        entity.setState("BY");
        entity.setCountry("DE");
        entity.setZipcode("80331");

        AddressResponse response = mapper.toResponse(entity);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.street()).isEqualTo("Hauptstr. 1");
        assertThat(response.city()).isEqualTo("München");
        assertThat(response.state()).isEqualTo("BY");
        assertThat(response.country()).isEqualTo("DE");
        assertThat(response.zipcode()).isEqualTo("80331");
    }

    // ======================================================
    // CREATE: REQUEST → ENTITY
    // ======================================================
    @Test
    void testToEntity() {
        AddressRequest request = new AddressRequest(
                "Teststr. 5",
                "Berlin",
                "BE",
                "DE",
                "10115"
        );

        Address entity = mapper.toEntity(request);

        assertThat(entity.getId()).isNull();
        assertThat(entity.getStreet()).isEqualTo("Teststr. 5");
        assertThat(entity.getCity()).isEqualTo("Berlin");
        assertThat(entity.getState()).isEqualTo("BE");
        assertThat(entity.getCountry()).isEqualTo("DE");
        assertThat(entity.getZipcode()).isEqualTo("10115");
    }

    // ======================================================
    // UPDATE (PUT/PATCH)
    // ======================================================
    @Test
    void testUpdateEntity() {
        Address existing = new Address();
        existing.setId(99L);
        existing.setStreet("Old Street");
        existing.setCity("Old City");
        existing.setState("XX");
        existing.setCountry("YY");
        existing.setZipcode("00000");

        AddressRequest update = new AddressRequest(
                null,          // street bleibt
                "New City",    // city wird geändert
                null,          // state bleibt
                "DE",          // country wird geändert
                null           // zipcode bleibt
        );

        mapper.updateEntity(existing, update);

        assertThat(existing.getId()).isEqualTo(99L);
        assertThat(existing.getStreet()).isEqualTo("Old Street");
        assertThat(existing.getCity()).isEqualTo("New City");
        assertThat(existing.getState()).isEqualTo("XX");
        assertThat(existing.getCountry()).isEqualTo("DE");
        assertThat(existing.getZipcode()).isEqualTo("00000");
    }

    // ======================================================
    // NULL IGNORE
    // ======================================================
    @Test
    void testNullIgnored() {
        Address existing = new Address();
        existing.setStreet("A");
        existing.setCity("B");
        existing.setState("C");
        existing.setCountry("D");
        existing.setZipcode("E");

        AddressRequest update = new AddressRequest(
                null,
                null,
                null,
                null,
                null
        );

        mapper.updateEntity(existing, update);

        assertThat(existing.getStreet()).isEqualTo("A");
        assertThat(existing.getCity()).isEqualTo("B");
        assertThat(existing.getState()).isEqualTo("C");
        assertThat(existing.getCountry()).isEqualTo("D");
        assertThat(existing.getZipcode()).isEqualTo("E");
    }
}
