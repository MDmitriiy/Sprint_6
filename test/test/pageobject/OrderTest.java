package pageobject;

import org.openqa.selenium.By;
import pageobject.pages.MainPage;
import pageobject.pages.OrderFinished;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;

    @ParameterizedTest(name = "Браузер: {0}, Данные: {1} {2}")
    @MethodSource("testDataProvider")
    void parameterizedOrderTest(
            BrowserSetup.Browser browser,
            String name,
            String lastName,
            String address,
            String station,
            String phone,
            String date,
            String period,
            String color
    ) {
        setupDriver(browser);
        executeTestScenario(name, lastName, address, station, phone, date, period, color);
    }

    private void setupDriver(BrowserSetup.Browser browser) {
        if (driver != null) {
            driver.quit();
        }
        driver = BrowserSetup.createDriver(browser);
        navigateToMainPage();
    }

    private void navigateToMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(d -> d.findElement(By.className("Home_Header__iJKdX")).isDisplayed());
    }

    private void executeTestScenario(
            String name,
            String lastName,
            String address,
            String station,
            String phone,
            String date,
            String period,
            String color
    ) {
        OrderFinished finishedPage = new MainPage(driver)
                .clickOrderButton()
                .fillAndSubmitForm(name, lastName, address, station, phone)
                .fillAndSubmitSecondStep(date, period, color);

        assertTrue(finishedPage.isSuccessDisplayed(), "Окно подтверждения заказа не отображается");
    }

    static Stream<Arguments> testDataProvider() {
        return Stream.of(BrowserSetup.Browser.values())
                .flatMap(browser -> Stream.of(
                        createTestData(browser, "Иван", "Иванов", "ул. Неизвестная 1",
                                "Новокузнецкая", "+32100000000", "2024-03-25", "сутки", "grey"),
                        createTestData(browser, "Петр", "Петров", "ул. Вторая 5",
                                "Дмитровская", "+12345679878", "2024-03-26", "двое суток", "black")
                ));
    }

    private static Arguments createTestData(
            BrowserSetup.Browser browser,
            String name,
            String lastName,
            String address,
            String station,
            String phone,
            String date,
            String period,
            String color
    ) {
        return Arguments.of(browser, name, lastName, address, station, phone, date, period, color);
    }

    @AfterEach
    void tearDown() {
            driver.quit();
        }
}