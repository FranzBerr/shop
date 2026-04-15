package bcs.com.shop.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @Size(max = 30) String firstName,
        @Size(max = 40) String lastName,
        @Email @Size(max = 40) String email,
        @Size(min = 5, max = 20) String phone,
        AddressRequest address
) {}


//import jakarta.validation.Valid;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.Size;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//// für PUT/PATCH
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class UserUpdateRequest {
//
//    @Size(min = 1, max = 40, message = "First name must be between 1 and 40 characters")
//    private String firstName;
//
//    @Size(min = 1, max = 40, message = "Last name must be between 1 and 40 characters")
//    private String lastName;
//
//    @Email(message = "Email must be valid")
//    private String email;
//
//    @Size(min = 5, max = 20, message = "Phone must be between 5 and 20 characters")
//    private String phone;
//
//    @Valid
//    private AddressRequest address;
//}
//
