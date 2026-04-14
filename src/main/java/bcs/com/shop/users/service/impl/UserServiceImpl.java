package bcs.com.shop.users.service.impl;

import bcs.com.shop.users.domain.User;
import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.dto.UserResponse;
import bcs.com.shop.users.mapper.UserMapper;
import bcs.com.shop.users.repository.UserRepository;
import bcs.com.shop.users.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // ======================================================
    // GET ALL
    // ======================================================
    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // ======================================================
    // GET BY ID
    // ======================================================
    @Override
    public Optional<UserResponse> fetchUser(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse);
    }

    // ======================================================
    // CREATE
    // ======================================================
    @Override
    public UserResponse create(UserRequest request) {
        User entity = userMapper.toEntity(request);

        // Falls du role NICHT im Request hast:
        // entity.setRole(UserRole.CUSTOMER);

        User saved = userRepository.save(entity);
        return userMapper.toResponse(saved);
    }

    // ======================================================
    // UPDATE
    // ======================================================
    @Override
    public Optional<UserResponse> update(Long id, UserRequest request) {
        return userRepository.findById(id)
                .map(existing -> {
                    userMapper.updateUserFromRequest(request, existing);
                    User updated = userRepository.save(existing);
                    return userMapper.toResponse(updated);
                });
    }
    // ======================================================
    // UPDATE Patch
    // ======================================================
    @Override
    public Optional<UserResponse> patch(Long id, UserRequest request) {
        return userRepository.findById(id)
                .map(existing -> {
                    userMapper.updateUserFromRequest(request, existing);
                    User updated = userRepository.save(existing);
                    return userMapper.toResponse(updated);
                });
    }
    // ======================================================
    // DELETE
    // ======================================================
    @Override
    public boolean delete(Long id) {
        return userRepository.findById(id)
                .map(user -> { userRepository.delete(user); return true; })
                .orElse(false);
    }
}
