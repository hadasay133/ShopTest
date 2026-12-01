package driverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver(BrowserType browserType) {
        boolean remote = RemoteDriverConfig.isRemoteExecution();
        boolean headless = RemoteDriverConfig.isHeadless() || remote;

        if (remote) {
            URL gridUrl = RemoteDriverConfig.getGridUrl();
            return createRemoteDriver(browserType, gridUrl, headless);
        }
        return createLocalDriver(browserType, headless);
    }

    private static WebDriver createLocalDriver(BrowserType browserType, boolean headless) {
        WebDriver driver = switch (browserType) {
            case FIREFOX -> new FirefoxDriver(buildFirefoxOptions(headless));
            case CHROME -> new ChromeDriver(buildChromeOptions(headless));
        };
        driver.manage().window().maximize();
        return driver;
    }

    private static WebDriver createRemoteDriver(BrowserType browserType, URL gridUrl, boolean headless) {
        WebDriver driver = switch (browserType) {
            case FIREFOX -> new RemoteWebDriver(gridUrl, buildFirefoxOptions(headless));
            case CHROME -> new RemoteWebDriver(gridUrl, buildChromeOptions(headless));
        };
        driver.manage().window().maximize();
        return driver;
    }

    private static ChromeOptions buildChromeOptions(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--window-size=1920,1080");
        if (headless) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions buildFirefoxOptions(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1920");
        options.addArguments("--height=1080");
        if (headless) {
            options.addArguments("-headless");
        }
        return options;
    }
}
