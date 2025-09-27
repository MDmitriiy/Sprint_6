package PageObject;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class DropdownTestParametrised {
    private WebDriver driver;
    private WebDriverWait wait;

    public enum BrowserType {CHROME, FIREFOX}

    private static final Map<Integer, String> EXPECTED_TEXTS = Map.of(
            0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    );

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    void testAllDropdownsInBrowser(BrowserType browserType) {
        initializeDriver(browserType);
        try {
            openMainPage();
            checkAllDropdowns();
        } finally {
            quitDriver();
        }
    }

    private void initializeDriver(BrowserType browserType) {
        if (browserType == BrowserType.CHROME) {
            driver = BrowserSetUp.createChromeDriver();
        } else {
            driver = BrowserSetUp.createFirefoxDriver();
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru");
    }

    private void checkAllDropdowns() {
        EXPECTED_TEXTS.forEach((index, expectedText) -> {
            String dropdownId = String.format("accordion__heading-%d", index);
            String contentId = String.format("accordion__panel-%d", index);

            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id(dropdownId)));
            scrollToElement(dropdown);
            clickDropdown(dropdown);

            WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(contentId)));
            verifyContent(content, index, expectedText);
        });
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    private void clickDropdown(WebElement dropdown) {
        try {
            dropdown.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
        }
    }

    private void verifyContent(WebElement content, int index, String expectedText) {
        assertAll(
                () -> assertTrue(content.isDisplayed(),
                        "Контент не отображается для индекса " + index),
                () -> assertEquals(expectedText, content.getText().trim(),
                        "Неверный текст для индекса " + index)
        );
    }

    private void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}