package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By proceedStep1Button = By.cssSelector("[data-test='proceed-1']");
    private final By proceedStep2Button = By.cssSelector("[data-test='proceed-2']");
    private final By proceedStep3Button = By.cssSelector("[data-test='proceed-3']");
    private final By anyProceedButton = By.cssSelector("button[data-test^='proceed-']");
    private final By paymentMethodSelect = By.cssSelector("[data-test='payment-method']");
    private final By finishButton = By.cssSelector("[data-test='finish']");
    private final By houseNumberInput = By.id("house_number");
    private final By cartTotalAmount = By.cssSelector("[data-test='cart-total']");

    public CartPage(WebDriver driver) {
        super(driver);
    }


    public CartPage clickProceedToCheckoutTwice() {
        clickOnElement(proceedStep1Button);
        clickOnElement(proceedStep2Button);
        return this;
    }

    public CartPage enterHouseNumber(String houseNumber) {
        WebElement input = waitForVisible(houseNumberInput);
        input.clear();
        input.sendKeys(houseNumber);
        return this;
    }

    public CartPage clickProceedAfterAddress() {
        clickOnElement(proceedStep3Button);
        return this;
    }

    private Select getPaymentSelect() {
        WebElement dropdownElement = waitForVisible(paymentMethodSelect);
        return new Select(dropdownElement);
    }

    public CartPage selectPaymentMethodByValue(String optionValue) {
        getPaymentSelect().selectByValue(optionValue);
        return this;
    }

    public CartPage selectPaymentMethodByVisibleText(String visibleText) {
        getPaymentSelect().selectByVisibleText(visibleText);
        return this;
    }

    public String getSelectedPaymentMethodText() {
        return getPaymentSelect().getFirstSelectedOption().getText().trim();
    }

    public List<String> getAvailablePaymentMethods() {
        return getPaymentSelect().getOptions().stream()
                .filter(option -> option.getAttribute("disabled") == null)
                .map(option -> option.getText().trim())
                .collect(Collectors.toList());
    }

    public double getCartTotal() {
        String rawTotal = waitForVisible(cartTotalAmount).getText().replace("$", "").trim();
        return Double.parseDouble(rawTotal);
    }

    public CartPage clickFinish() {
        clickOnElement(finishButton);
        return this;
    }

    public CartPage completeCheckoutUntilPayment(String houseNumber, String paymentMethodValue) {
        return clickProceedToCheckoutTwice()
                .enterHouseNumber(houseNumber)
                .clickProceedAfterAddress()
                .selectPaymentMethodByValue(paymentMethodValue);
    }



}