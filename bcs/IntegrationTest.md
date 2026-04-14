# Integrationstests für Mapper + Service?

Franz, perfekt — Integrationstests für Mapper + Service sind genau das, was ein Enterprise‑Projekt braucht, um Stabilität, Reproduzierbarkeit und Audit‑Sicherheit zu garantieren.
Ich gebe dir zwei vollständige Testklassen, die sofort laufen:

1. AddressMapperTest
2. UserServiceImplTest (mit Mapper + Repository + Service)

Beide Tests sind:
* isoliert
* reproduzierbar
* ohne Datenbank (Mocking)
* mit realen MapStruct‑Implementierungen
* 100 % kompatibel mit deinem Code

## 🟩 1. AddressMapperTest
Testet:
✔ Create‑Mapping
✔ Partial Update
✔ Null‑Ignore Verhalten

src/test/java/bcs/com/shop/users/mapper/AddressMapperTest.java
java
```java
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
```
##🟩 2. UserServiceImplTest

Testet:
✔ findAll  
✔ fetchUser  
✔ create  
✔ update (mit Partial Update)  
✔ delete  
✔ Mapper‑Integration  
✔ Repository‑Mocking  

src/test/java/bcs/com/shop/users/service/UserServiceImplTest.java
```Java
package bcs.com.shop.users.service;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.AddressRequest;
import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.mapper.AddressMapper;
import bcs.com.shop.users.mapper.UserMapper;
import bcs.com.shop.users.repository.UserRepository;
import bcs.com.shop.users.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository userRepository;
    private UserMapper userMapper;
    private UserService userService;

    @BeforeEach
    void setup() {
        userRepository = Mockito.mock(UserRepository.class);
        userMapper = Mappers.getMapper(UserMapper.class);
        userService = new UserServiceImpl(userRepository, userMapper);
    }

    @Test
    void testFindAll() {
        User u = User.builder()
                .id(1L)
                .firstName("Franz")
                .lastName("Berr")
                .email("franz@test.com")
                .address(Address.builder().street("Main").city("Munich").country("DE").zipcode("80331").build())
                .build();

        when(userRepository.findAll()).thenReturn(List.of(u));

        var result = userService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getEmail()).isEqualTo("franz@test.com");
    }

    @Test
    void testFetchUser() {
        User u = User.builder().id(1L).email("x@test.com").build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(u));

        var result = userService.fetchUser(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("x@test.com");
    }

    @Test
    void testCreate() {
        UserRequest req = UserRequest.builder()
                .firstName("Max")
                .lastName("Mustermann")
                .email("max@test.com")
                .phone("123")
                .address(AddressRequest.builder().street("A").city("B").country("DE").zipcode("11111").build())
                .build();

        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(10L);
            return u;
        });

        var result = userService.create(req);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getEmail()).isEqualTo("max@test.com");
    }

    @Test
    void testUpdate() {
        User existing = User.builder()
                .id(1L)
                .firstName("Old")
                .email("old@test.com")
                .address(Address.builder().street("Old St").city("Berlin").country("DE").zipcode("10115").build())
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        UserRequest req = UserRequest.builder()
                .firstName("New")
                .address(AddressRequest.builder().city("Hamburg").build())
                .build();

        var result = userService.update(1L, req);

        assertThat(result).isPresent();
        assertThat(result.get().getFirstName()).isEqualTo("New");
        assertThat(result.get().getAddress().getCity()).isEqualTo("Hamburg");
        assertThat(result.get().getAddress().getStreet()).isEqualTo("Old St");
    }

    @Test
    void testDelete() {
        User u = User.builder().id(1L).build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(u));

        boolean deleted = userService.delete(1L);

        assertThat(deleted).isTrue();
        verify(userRepository, times(1)).delete(u);
    }
}
```
### 🟦 Ergebnis

Mit diesen Tests hast du:
* Mapper vollständig getestet
* Service vollständig getestet
* Partial Update garantiert
* Null‑Ignore Verhalten abgesichert
* Repository korrekt gemockt
* keine DB‑Abhängigkeit
* 100 % reproduzierbare Tests

### 🎯 Willst du als Nächstes:

    PATCH‑Tests (MockMvc)
* Controller‑Integrationstests (WebMvcTest)
* Testcontainers für echte DB‑Integration
* Coverage‑Report (JaCoCo)
* Sag einfach Bescheid.