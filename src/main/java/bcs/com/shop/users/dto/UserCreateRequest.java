package bcs.com.shop.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(

        @NotBlank(message = "First name is required")
        @Size(max = 30)
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 30)
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        @Size(max = 50)
        String email,

        @NotBlank(message = "Phone is required")
        @Size(max = 20)

        String phone,


        AddressRequest address
) {}


//package bcs.com.shop.users.dto;
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.*;
//
//@Setter @Getter
//@NoArgsConstructor
//@AllArgsConstructor
////@Builder
//public class UserCreateRequest extends UserRequest {
//    @NotBlank(message = "First name is required")
//    @Size(max = 30)
//    private String firstName;
//
//    @NotBlank(message = "Last name is required")
//    @Size(max = 30)
//    private String lastName;
//
//    @NotBlank(message = "Email is required")
//    @Email(message = "Email must be valid")
//    @Size(max = 50)
//    private String email;
//
//    @NotBlank(message = "Phone is required")
//    @Size(max = 20)
//    private String phone;
//    private AddressRequest address;
//
////    public UserCreateRequest(String max, String mustermann, String mail, String number, String customer, AddressRequest addressRequest) {
////    }
//}
