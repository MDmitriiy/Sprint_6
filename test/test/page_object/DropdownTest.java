package page_object;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import page_object.pages.MainPage;
import java.util.Map;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

public class DropdownTest {
    private WebDriver driver;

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

    static Stream<Arguments> browserAndDropdownProvider() {
        return Stream.of(BrowserSetup.Browser.values())
                .flatMap(browser -> EXPECTED_TEXTS.entrySet().stream()
                        .map(entry -> Arguments.of(browser, entry.getKey(), entry.getValue())));
    }

    @ParameterizedTest(name = "{0} | Дропдаун #{1}")
    @MethodSource("browserAndDropdownProvider")
    void testAllBrowsersAndDropdowns(BrowserSetup.Browser browser, int index, String expectedText) {
        driver = BrowserSetup.createDriver(browser);
        MainPage mainPage = new MainPage(driver);

        WebElement dropdown = mainPage.getDropdown(index);
        mainPage.scrollToElement(dropdown);
        mainPage.clickDropdown(dropdown);

        WebElement content = mainPage.getDropdownContent(index);
        assertContent(content, index, expectedText);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null; // Явное обнуление ссылки
        }
    }

    private void assertContent(WebElement content, int index, String expected) {
        assertAll(
                () -> assertTrue(content.isDisplayed(),
                        "Контент не отображается для элемента " + index),
                () -> assertEquals(expected, content.getText().trim(),
                        "Несоответствие текста для элемента " + index)
        );
    }
}