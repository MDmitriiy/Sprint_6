package page_object.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    public final WebDriver driver;
    private final WebDriverWait wait;

    private static final String DROPDOWN_ID_FORMAT = "accordion__heading-%d";
    private static final String CONTENT_ID_FORMAT = "accordion__panel-%d";
    private final By orderButton = By.xpath("//button[text()='Заказать']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://qa-scooter.praktikum-services.ru");
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void clickDropdown(WebElement dropdown) {
        try {
            dropdown.click();
        } catch (WebDriverException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
        }
    }

    public WebElement getDropdown(int index) {
        return wait.until(ExpectedConditions.elementToBeClickable(
                By.id(String.format(DROPDOWN_ID_FORMAT, index))
        ));
    }

    public WebElement getDropdownContent(int index) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id(String.format(CONTENT_ID_FORMAT, index))
        ));
    }

    public OrderStepOne clickOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
        return new OrderStepOne(driver);
    }
}