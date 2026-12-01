package pages;

import dtoObjects.CustomerDTO;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage extends BasePage {
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By birthDateInput = By.id("birthDate");
    private final By zipCodeInput = By.id("zipCode");
    private final By houseNumberInput = By.id("houseNumber");
    private final By streetInput = By.id("street");
    private final By cityInput = By.id("city");
    private final By districtInput = By.id("district");
    private final By phoneInput = By.id("phone");
    private final By emailInput = By.id("email");
    private final By passwordInput = By.id("password");
    private final By registerButton = By.cssSelector("type='submit']");


    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    private void fillFirstName(String firstName) {
        sendKeysToElement(firstNameInput, firstName);
    }

    private void fillLastName(String lastName) {
        sendKeysToElement(lastNameInput, lastName);
    }

    private void fillBirthDate(String birthDate) {
        sendKeysToElement(birthDateInput, birthDate);
    }

    private void fillZipCode(String zipCode) {
        sendKeysToElement(zipCodeInput, zipCode);
    }

    private void fillHouseNumber(String houseNumber) {
        sendKeysToElement(houseNumberInput, houseNumber);
    }

    private void fillStreet(String street) {
        sendKeysToElement(streetInput, street);
    }

    private void fillCity(String city) {
        sendKeysToElement(cityInput, city);
    }

    private void fillDistrict(String district) {
        sendKeysToElement(districtInput, district);
    }

    private void fillPhone(String phone) {
        sendKeysToElement(phoneInput, phone);
    }

    private void fillEmail(String email) {
        sendKeysToElement(emailInput, email);
    }

    private void fillPassword(String password) {
        sendKeysToElement(passwordInput, password);
    }
    private void clickRegister( ) {
        clickOnElement(registerButton);
    }


    public SignInPage fillRegistrationForm(CustomerDTO customerDTO) {

        fillFirstName(customerDTO.getFirstName());
        fillLastName(customerDTO.getLastName());
        fillBirthDate(customerDTO.getBirthDate().toString());
        fillZipCode(customerDTO.getZipCode());
        fillHouseNumber(customerDTO.getHouseNumber());
        fillStreet(customerDTO.getStreet());
        fillCity(customerDTO.getCity());
        fillDistrict(customerDTO.getDistrict());
        fillPhone(customerDTO.getPhone());
        fillEmail(customerDTO.getEmail());
        fillPassword(customerDTO.getPasswordHash());
        clickRegister();
        return new SignInPage(driver);
    }



}
