package pages;

import dtoObjects.customer.CustomerDTO;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage extends BasePage {
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By birthDateInput = By.id("dob");
    private final By zipCodeInput = By.id("postal_code");
    private final By houseNumberInput = By.id("house_number");
    private final By country = By.id("country");
    private final By streetInput = By.id("street");
    private final By cityInput = By.id("city");
    private final By districtInput = By.id("district");
    private final By phoneInput = By.id("phone");
    private final By emailInput = By.id("email");
    private final By passwordInput = By.id("password");
    private final By registerButton = By.cssSelector("button[type='submit']");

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

//    public Select getCountrySelect() {
//
//        WebElement dropdownElement = waitForVisible(country);
//        return new Select(dropdownElement);
//    }
//
//
//    public void selectCountry(String optionValue) {
//        clickOnElement(country);
//        getCountrySelect().selectByValue(optionValue);
//    }


    public void selectCountry(String optionValue) {

        WebElement dropdownElement = waitForVisible(country);

        dropdownElement.click();

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(dropdownElement));
        Select select = new Select(dropdownElement);
        select.selectByValue(optionValue);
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
        selectCountry(customerDTO.getCountry());
        fillZipCode(customerDTO.getZipCode());
        fillHouseNumber(customerDTO.getHouseNumber());
        fillStreet(customerDTO.getStreet());
        fillPhone(customerDTO.getPhone());
        fillEmail(customerDTO.getEmail());
        fillPassword(customerDTO.getPasswordHash());
        clickRegister();
        return new SignInPage(driver);
    }



}
