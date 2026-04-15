package bcs.com.shop.users.controller;

import bcs.com.shop.users.dto.UserCreateRequest;
import bcs.com.shop.users.dto.UserResponse;
import bcs.com.shop.users.dto.UserUpdateRequest;
import bcs.com.shop.users.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // ======================================================
    // CREATE
    // ======================================================
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserCreateRequest request) {
        UserResponse created = service.createUser(request);
        URI location = URI.create("/api/v1/users/" + created.id());
        return ResponseEntity.created(location).body(created);
    }

    // ======================================================
    // GET BY ID
    // ======================================================
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUserById(id));
    }

    // ======================================================
    // FIND ALL
    // ======================================================
    @GetMapping
    public ResponseEntity<List<UserResponse>> findAllUsers() {
        return ResponseEntity.ok(service.findAllUsers());
    }

    // ======================================================
    // UPDATE (PUT)
    // ======================================================
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @RequestBody UserUpdateRequest request
    ) {
        return ResponseEntity.ok(service.updateUser(id, request));
    }

    // ======================================================
    // PATCH
    // ======================================================
    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> patchUser(
            @PathVariable Long id,
            @RequestBody UserUpdateRequest request
    ) {
        return ResponseEntity.ok(service.updateUser(id, request));
    }

    // ======================================================
    // DELETE
    // ======================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
