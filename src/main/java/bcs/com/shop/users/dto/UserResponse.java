package bcs.com.shop.users.dto;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String role,
        AddressResponse address
) {}