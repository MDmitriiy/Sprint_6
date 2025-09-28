package page_object;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;

public class BrowserSetup {
    public enum Browser {
        CHROME("119.0.6045.105"),
        FIREFOX("115.0");

        private final String version;

        Browser(String version) {
            this.version = version;
        }
    }

    public static WebDriver createDriver(Browser browser) {
        switch (browser) {
            case CHROME:
                return createChromeDriver(browser.version);
            case FIREFOX:
                return createFirefoxDriver(browser.version);
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    private static WebDriver createChromeDriver(String version) {
        WebDriverManager.chromedriver()
                .browserVersion(version)
                .setup();

        ChromeOptions options = new ChromeOptions()
                .addArguments(
                        "--no-sandbox",
                        "--disable-dev-shm-usage",
                        "--window-size=1920,1080"
                );

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }

    private static WebDriver createFirefoxDriver(String version) {
        WebDriverManager.firefoxdriver()
                .browserVersion(version)
                .setup();

        FirefoxOptions options = new FirefoxOptions()
                .addArguments(
                        "--width=1920",
                        "--height=1080"
                );

        WebDriver driver = new FirefoxDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
}