package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccount extends BasePage {
    private final By name = By.id("menu");



    public MyAccount(WebDriver driver) {
        super(driver);
    }


    public String getNameText() {
        getText(name);
        return getText(name);
    }

}
