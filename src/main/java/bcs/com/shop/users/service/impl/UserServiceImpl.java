package bcs.com.shop.users.service.impl;

import bcs.com.shop.users.domain.Address;
import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.*;
import bcs.com.shop.users.mapper.AddressMapper;
import bcs.com.shop.users.mapper.UserMapper;
import bcs.com.shop.users.repository.UserRepository;
import bcs.com.shop.users.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper userMapper;
    private final AddressMapper addressMapper;

    public UserServiceImpl(UserRepository repository,
                           UserMapper userMapper,
                           AddressMapper addressMapper) {
        this.repository = repository;
        this.userMapper = userMapper;
        this.addressMapper = addressMapper;
    }

    // ======================================================
    // CREATE
    // ======================================================
    @Override
    public UserResponse createUser(UserCreateRequest request) {

        User entity = userMapper.toEntity(request);

        // Address separat mappen
        Address address = addressMapper.toEntity(request.address());
        entity.setAddress(address);

        User saved = repository.save(entity);

        return userMapper.toResponse(saved);
    }

    // ======================================================
    // GET BY ID
    // ======================================================
    @Override
    public UserResponse getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        return userMapper.toResponse(user);
    }

    // ======================================================
    // FIND ALL
    // ======================================================
    @Override
    public List<UserResponse> findAllUsers() {
        return repository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // ======================================================
    // UPDATE (PUT/PATCH)
    // ======================================================
    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest request) {

        User existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        // User-Felder aktualisieren
        userMapper.updateEntity(request, existing);

        // Address-Felder aktualisieren
        if (request.address() != null) {
            if (existing.getAddress() == null) {
                existing.setAddress(new Address());
            }
            addressMapper.updateEntity(existing.getAddress(), request.address());
        }

        User saved = repository.save(existing);

        return userMapper.toResponse(saved);
    }

    // ======================================================
    // DELETE
    // ======================================================
    @Override
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
