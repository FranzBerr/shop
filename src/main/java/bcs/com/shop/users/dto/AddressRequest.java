package bcs.com.shop.users.dto;

public record AddressRequest(
        String street,
        String city,
        String state,
        String country,
        String zipcode
){}

//package bcs.com.shop.users.dto;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;
//import lombok.*;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class AddressRequest {
//    @NotBlank(message = "Street is required")
//    private String street;
//
//    @NotBlank(message = "City is required")
//    private String city;
//
//
//    @NotBlank(message = "Country is required")
//    private String state;
//
//    @NotBlank(message = "Country is required")
//    private String country;
//
//    @NotBlank(message = "Zipcode is required")
//    @Size(max = 10, message = "Zipcode must not exceed 10 characters")
//    private String zipcode;
//}
