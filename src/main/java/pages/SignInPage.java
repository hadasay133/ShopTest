package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class SignInPage extends BasePage {

    private final By addToCartBtn = By.cssSelector("[data-test='register-link']");
    private final By email = By.id("email");
    private final By password = By.id("password");
    private final By logInButton = By.cssSelector("input[type='submit']");
    public SignInPage(WebDriver driver) {
        super(driver);
    }

    public SignUpPage clickOnRegisterYourAccount() {
        clickOnElement(addToCartBtn);
        return new SignUpPage(driver);

    }

    private void fillEmail(String email) {
        sendKeysToElement(this.email, email);
    }

    private void fillPassword(String password) {
        sendKeysToElement(this.password, password);
    }

    private void clickOnLogInButton() {
        clickOnElement(logInButton);
    }


    public MyAccount signIn(String email, String password) {
        fillEmail(email);
        fillPassword(password);
        clickOnLogInButton();
        return new MyAccount(driver);
    }

}
