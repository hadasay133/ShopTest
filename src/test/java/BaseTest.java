import driverManager.BrowserType;
import driverManager.DriverFactory;
import driverManager.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class BaseTest {

    protected static final String BASE_URL = "https://practicesoftwaretesting.com";
    private static final String ALLURE_RESULTS_DIR = ".idea/allure-results";
    private static final AtomicBoolean ALLURE_CLEANED = new AtomicBoolean(false);

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    protected void setUp() {
        cleanAllureResultsOnce();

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

    private static void cleanAllureResultsOnce() {
        if (!ALLURE_CLEANED.compareAndSet(false, true)) {
            return;
        }

        Path resultsPath = Paths.get(ALLURE_RESULTS_DIR);
        if (!Files.exists(resultsPath)) {
            return;
        }

        try (var walk = Files.walk(resultsPath)) {
            walk.sorted(Comparator.reverseOrder())
                    .filter(path -> !path.equals(resultsPath))
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException e) {
                            System.err.println("Failed to delete Allure result file: " + path + " - " + e.getMessage());
                        }
                    });
        } catch (IOException e) {
            System.err.println("Failed to clean Allure results directory: " + e.getMessage());
        }
    }
}