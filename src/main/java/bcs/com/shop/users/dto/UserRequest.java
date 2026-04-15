package bcs.com.shop.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank @Size(max = 30) String firstName,
        @NotBlank @Size(max = 40) String lastName,
        @NotBlank @Email @Size(max = 40) String email,
        @NotBlank @Size(min = 5, max = 20) String phone,
        String role,
        AddressRequest address
) {}


//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.*;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class UserRequest {
//
//    @NotBlank(message = "First name is required")
//    @Size(max = 30, message = "First name must be at most 30 characters")
//    private String firstName;
//
//    @NotBlank(message = "Last name is required")
//    @Size(max = 40, message = "Last name must be at most 40 characters")
//    private String lastName;
//
//    @NotBlank(message = "Email is required")
//    @Email(message = "Email must be valid")
//    @Size(max = 40, message = "Email must be at most 40 characters")
//    private String email;
//
//    @NotBlank(message = "Phone is required")
//    @Size(min = 5, max = 20, message = "Phone must be between 5 and 20 characters")
//    private String phone;
//
//    private AddressRequest address;
//}
//
//
