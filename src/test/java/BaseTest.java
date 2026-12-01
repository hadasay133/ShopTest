import driverManager.BrowserType;
import driverManager.DriverFactory;
import driverManager.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

public abstract class BaseTest {

         protected static final String BASE_URL = "https://practicesoftwaretesting.com";
         protected WebDriver driver;

         @BeforeMethod(alwaysRun = true)
         protected void setUp() {
             String browserProp = System.getProperty("browser", "CHROME");
             BrowserType browserType = BrowserType.fromString(browserProp);

             driver = DriverFactory.createDriver(browserType);
             DriverManager.setDriver(driver);
             driver.get(BASE_URL);
         }

    @AfterMethod(alwaysRun = true)
    protected void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                WebDriver currentDriver = DriverManager.getDriver();
                byte[] screenshot = ((TakesScreenshot) currentDriver).getScreenshotAs(OutputType.BYTES);
                io.qameta.allure.Allure.addAttachment(
                        "Failure Screenshot - " + result.getName(),
                        "image/png",
                        new java.io.ByteArrayInputStream(screenshot),
                        "png"
                );
            }
        } catch (Exception e) {
            System.err.println("Failed to capture Allure screenshot: " + e.getMessage());
        } finally {
            DriverManager.quitDriver();
        }
    }
}
