package pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.CartPage;
import pages.HomePage;
import pages.SignInPage;

public class HeaderComponent extends BasePage {


    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    private By getLinkLocator(NavigationLinks navigationLink) {
        return By.cssSelector(
                "[data-test='nav-" + navigationLink.toString() + "']"
        );
    }

    public BasePage clickOnButton(NavigationLinks navigationLink) {

        clickOnElement(getLinkLocator(navigationLink));

        switch (navigationLink) {

            case SIGN_IN:
                return new SignInPage(driver);

            case CART:
                return new CartPage(driver);

            case HOME:
                return new HomePage(driver);
            default:
                throw new IllegalArgumentException("Unknown link");
        }
    }
}
