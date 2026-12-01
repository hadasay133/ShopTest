package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage{

    private final By addToCartBtn = By.cssSelector("[data-test='add-to-cart']");
    private final By productTitle = By.cssSelector("[data-test='product-name']");
    private final By unitPrice = By.cssSelector("[data-test='unit-price']");
    private final By toastSuccessAlert = By.cssSelector(".toast-success, [role='alert']");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailsPage clickAddToCart() {
        clickOnElement(addToCartBtn);
        waitForVisible(toastSuccessAlert);
        return this;
    }

    public String getProductName() {
        return waitForVisible(productTitle).getText().trim();
    }

    public double getProductPrice() {
        String rawPrice = waitForVisible(unitPrice).getText().replace("$", "").trim();
        return Double.parseDouble(rawPrice);
    }



}
