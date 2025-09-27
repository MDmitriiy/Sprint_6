package PageObject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderFinished extends MainPage {
    // Локатор кнопка Посмотреть статус
    private final By modalContainer = By.xpath("//button[text()='Посмотреть статус']");

    public OrderFinished(WebDriver driver) {
        super(driver);
    }

    public boolean isSuccessDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalContainer));
        return driver.findElement(modalContainer).isDisplayed();
    }
}