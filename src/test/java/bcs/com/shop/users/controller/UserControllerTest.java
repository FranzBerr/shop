package bcs.com.shop.users.controller;

import bcs.com.shop.users.dto.*;
import bcs.com.shop.users.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService service;

    @BeforeEach
    void setUp() {}

    @AfterEach
    void tearDown() {
        reset(service);
    }

    // ======================================================
    // CREATE
    // ======================================================
    @Test
    void createUser() throws Exception {

        UserCreateRequest req = new UserCreateRequest(
                "Max",
                "Mustermann",
                "max@test.com",
                "123",
                new AddressRequest("A", "B", "C", "DE", "11111")
        );

        UserResponse resp = new UserResponse(
                1L,
                "Max",
                "Mustermann",
                "max@test.com",
                "123",
                new AddressResponse("A", "B", "C", "DE", "11111")
        );

        when(service.createUser(any())).thenReturn(resp);

        mockMvc.perform(post("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/v1/users/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Max"));
    }

    // ======================================================
    // GET BY ID
    // ======================================================
    @Test
    void getUserById() throws Exception {

        UserResponse resp = new UserResponse(
                10L,
                "Anna",
                "Schmidt",
                "anna@test.com",
                "999",
                null
        );

        when(service.getUserById(10L)).thenReturn(resp);

        mockMvc.perform(get("/api/v1/users/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.firstName").value("Anna"));
    }

    // ======================================================
    // FIND ALL
    // ======================================================
    @Test
    void findAllUsers() throws Exception {

        List<UserResponse> list = List.of(
                new UserResponse(1L, "A", "X", "a@test.com", "1", null),
                new UserResponse(2L, "B", "Y", "b@test.com", "2", null)
        );

        when(service.findAllUsers()).thenReturn(list);

        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }

    // ======================================================
    // UPDATE (PUT)
    // ======================================================
    @Test
    void updateUser() throws Exception {

        UserUpdateRequest req = new UserUpdateRequest(
                "New",
                null,
                null,
                null,
                new AddressRequest(null, "NewCity", null, null, null)
        );

        UserResponse resp = new UserResponse(
                5L,
                "New",
                "User",
                "old@test.com",
                "123",
                new AddressResponse("X", "NewCity", "Z", "DE", "00000")
        );

        when(service.updateUser(eq(5L), any())).thenReturn(resp);

        mockMvc.perform(put("/api/v1/users/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("New"))
                .andExpect(jsonPath("$.address.city").value("NewCity"));
    }

    // ======================================================
    // PATCH
    // ======================================================
    @Test
    void patchUser() throws Exception {

        UserUpdateRequest req = new UserUpdateRequest(
                null,
                "Updated",
                null,
                null,
                null
        );

        UserResponse resp = new UserResponse(
                5L,
                "Old",
                "Updated",
                "old@test.com",
                "123",
                null
        );

        when(service.updateUser(eq(5L), any())).thenReturn(resp);

        mockMvc.perform(patch("/api/v1/users/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Updated"));
    }

    // ======================================================
    // DELETE
    // ======================================================
    @Test
    void deleteUser() throws Exception {

        mockMvc.perform(delete("/api/v1/users/7"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).deleteUser(7L);
    }
}
