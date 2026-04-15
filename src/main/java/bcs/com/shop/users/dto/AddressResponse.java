package bcs.com.shop.users.dto;

public record AddressResponse(
        Long id,
        String street,
        String city,
        String state,
        String country,
        String zipcode
) {}



//import lombok.*;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class AddressResponse {
//    private Long id;
//    private String street;
//    private String city;
//    private String state;
//    private String country;
//    private String zipcode;
//}
