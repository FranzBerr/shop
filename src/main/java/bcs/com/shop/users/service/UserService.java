package bcs.com.shop.users.service;

import bcs.com.shop.users.dto.UserRequest;
import bcs.com.shop.users.dto.UserResponse;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<UserResponse> findAll();

    Optional<UserResponse> fetchUser(Long id);

    UserResponse create(UserRequest request);

    Optional<UserResponse> update(Long id, UserRequest request);
    Optional<UserResponse> patch(Long id, UserRequest request);

    boolean delete(Long id);
}
