package bcs.com.shop.users.service;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.*;
import bcs.com.shop.users.mapper.AddressMapper;
import bcs.com.shop.users.mapper.UserMapper;
import bcs.com.shop.users.repository.UserRepository;
import bcs.com.shop.users.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepository repository;
    private UserMapper userMapper;
    private AddressMapper addressMapper;
    private UserServiceImpl service;

    @BeforeEach
    void setup() throws Exception {
        repository = mock(UserRepository.class);

        userMapper = Mappers.getMapper(UserMapper.class);
        addressMapper = Mappers.getMapper(AddressMapper.class);

        // AddressMapper in UserMapperImpl injizieren
        var field = userMapper.getClass().getDeclaredField("addressMapper");
        field.setAccessible(true);
        field.set(userMapper, addressMapper);

        service = new UserServiceImpl(repository, userMapper, addressMapper);
    }


    // ======================================================
    // CREATE
    // ======================================================
    @Test
    void testCreateUser() {
        UserCreateRequest req = new UserCreateRequest(
                "Max",
                "Mustermann",
                "max@test.com",
                "123",
                new AddressRequest("A", "B", "C", "DE", "11111")
        );

        User saved = new User();
        saved.setId(1L);
        saved.setFirstName("Max");
        saved.setLastName("Mustermann");
        saved.setEmail("max@test.com");
        saved.setPhone("123");

        Address addr = new Address();
        addr.setStreet("A");
        addr.setCity("B");
        addr.setState("C");
        addr.setCountry("DE");
        addr.setZipcode("11111");
        saved.setAddress(addr);

        when(repository.save(any(User.class))).thenReturn(saved);

        UserResponse response = service.createUser(req);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.firstName()).isEqualTo("Max");
        assertThat(response.address().zipcode()).isEqualTo("11111");

        verify(repository, times(1)).save(any(User.class));
    }

    // ======================================================
    // GET BY ID
    // ======================================================
    @Test
    void testGetUserById() {
        User user = new User();
        user.setId(10L);
        user.setFirstName("Anna");
        user.setLastName("Schmidt");
        user.setEmail("anna@test.com");

        when(repository.findById(10L)).thenReturn(Optional.of(user));

        UserResponse response = service.getUserById(10L);

        assertThat(response.id()).isEqualTo(10L);
        assertThat(response.firstName()).isEqualTo("Anna");
    }

    // ======================================================
    // FIND ALL
    // ======================================================
    @Test
    void testFindAllUsers() {
        User u1 = new User();
        u1.setId(1L);
        u1.setFirstName("A");

        User u2 = new User();
        u2.setId(2L);
        u2.setFirstName("B");

        when(repository.findAll()).thenReturn(List.of(u1, u2));

        List<UserResponse> list = service.findAllUsers();

        assertThat(list).hasSize(2);
        assertThat(list.get(0).id()).isEqualTo(1L);
        assertThat(list.get(1).id()).isEqualTo(2L);
    }

    // ======================================================
    // UPDATE
    // ======================================================
    @Test
    void testUpdateUser() {
        User existing = new User();
        existing.setId(5L);
        existing.setFirstName("Old");
        existing.setLastName("User");
        existing.setEmail("old@test.com");

        Address addr = new Address();
        addr.setStreet("X");
        addr.setCity("Y");
        addr.setState("Z");
        addr.setCountry("DE");
        addr.setZipcode("00000");
        existing.setAddress(addr);

        when(repository.findById(5L)).thenReturn(Optional.of(existing));
        when(repository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        UserUpdateRequest update = new UserUpdateRequest(
                "New",
                null,
                null,
                null,
                new AddressRequest(null, "NewCity", null, null, null)
        );

        UserResponse response = service.updateUser(5L, update);

        assertThat(response.firstName()).isEqualTo("New");
        assertThat(response.address().city()).isEqualTo("NewCity");
        assertThat(response.address().zipcode()).isEqualTo("00000"); // unchanged
    }

    // ======================================================
    // DELETE
    // ======================================================
    @Test
    void testDeleteUser() {
        service.deleteUser(7L);
        verify(repository, times(1)).deleteById(7L);
    }
}
