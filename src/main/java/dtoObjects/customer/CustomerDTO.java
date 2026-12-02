package dtoObjects.customer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
public class CustomerDTO {

    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String country;
    private String zipCode;
    private String houseNumber;
    private String street;
    private String city;
    private String district;
    private String phone;
    private String email;
    private String passwordHash;


}