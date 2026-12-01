package dtoObjects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@AllArgsConstructor
@Getter
@Setter
public class CustomerDTO {

    private String firstName;
    private String lastName;
    private Date birthDate;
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