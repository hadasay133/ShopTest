package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    private final By productCards = By.cssSelector("a.card[data-test^='product-']");
    private final By cardPriceRelative = By.cssSelector("[data-test='product-price']");
    private final By cardNameRelative = By.cssSelector("[data-test='product-name']");
    private final ProductDetailsPage productPage = new ProductDetailsPage(driver);


    public HomePage(WebDriver driver) {
        super(driver);
    }


    public HomePage addProductsByCount(int count) {
        List<WebElement> initialCards = waitForAllVisible(productCards);
        int itemsToAdd = Math.min(count, initialCards.size());

        for (int i = 0; i < itemsToAdd; i++) {
            List<WebElement> currentCards = waitForAllVisible(productCards);
            currentCards.get(i).click();

            productPage.clickAddToCart();

            driver.navigate().back();
        }
        return this;
    }


    public double addProductsUpToBudget(double maxBudget) {
        double currentTotal = 0.0;
        int totalCards = waitForAllVisible(productCards).size();

        for (int i = 0; i < totalCards; i++) {
            List<WebElement> currentCards = waitForAllVisible(productCards);
            WebElement card = currentCards.get(i);

            double price = extractPriceFromCard(card);

            if (currentTotal + price <= maxBudget) {
                card.click();

                productPage.clickAddToCart();
                currentTotal += price;

                driver.navigate().back();
            }
        }
        return currentTotal;
    }

    private double extractPriceFromCard(WebElement card) {
        String priceText = card.findElement(cardPriceRelative)
                .getText()
                .replace("$", "")
                .trim();
        return Double.parseDouble(priceText);
    }
}