package PageObject;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;

public class BrowserSetUp {
    // Версии браузеров
    private static final String CHROME_VERSION = "119.0.6045.105";
    private static final String FIREFOX_VERSION = "115.0";

    public static WebDriver createChromeDriver() {
        // Настройка Chrome с конкретной версией
        ChromeOptions options = new ChromeOptions()
                .addArguments(
                        "--no-sandbox",
                        "--disable-dev-shm-usage",
                        "--window-size=1920,1080"
                );

        WebDriverManager.chromedriver()
                .browserVersion(CHROME_VERSION)
                .setup();

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }

    public static WebDriver createFirefoxDriver() {
        // Настройка Firefox
        FirefoxOptions options = new FirefoxOptions()
                .addArguments(
                        "--width=1920",
                        "--height=1080"
                );

        WebDriverManager.firefoxdriver()
                .browserVersion(FIREFOX_VERSION)
                .setup();

        WebDriver driver = new FirefoxDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
}
