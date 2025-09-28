package page_object;

import page_object.pages.MainPage;
import page_object.pages.OrderFinished;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {
    private WebDriver driver;


    @ParameterizedTest(name = "Браузер: {0}, Данные: {1} {2}")
    @MethodSource("provideOrderTestData")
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
        initializeDriver(browser);
        try {
            OrderFinished finishedPage = new MainPage(driver)
                    .clickOrderButton()
                    .fillAndSubmitForm(
                            name,
                            lastName,
                            address,
                            station,
                            phone
                    )
                    .fillAndSubmitSecondStep(
                            date,
                            period,
                            color
                    );

            assertTrue(finishedPage.isSuccessDisplayed(), "Окно успеха не отображается");
        } finally {
            tearDown();
        }
    }

    private void initializeDriver(BrowserSetup.Browser browser) {
        driver = BrowserSetup.createDriver(browser);

        driver.get("https://qa-scooter.praktikum-services.ru/");
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(d -> d.findElement(By.className("Home_Header__iJKdX")).isDisplayed());
    }

    static Stream<Arguments> provideOrderTestData() {
        return Stream.of(BrowserSetup.Browser.values()).flatMap(browser ->
                Stream.of(
                        Arguments.of(
                                browser,
                                "Иван",
                                "Иванов",
                                "ул. неизвестная 1",
                                "Новокузнецкая",
                                "+32100000000",
                                "2024-03-25",
                                "сутки",
                                "grey"
                        ),
                        Arguments.of(
                                browser,
                                "Петр",
                                "Петров",
                                "ул. Вторая 5",
                                "Дмитровская",
                                "+12345679878",
                                "2024-03-26",
                                "двое суток",
                                "black"
                        )
                ));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}