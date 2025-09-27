package PageObject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    public final WebDriver driver;
    // Локатор кнопки заказать
    private final By orderButton = By.xpath("/html/body/div/div/div[1]/div[1]/div[2]/button[1]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public OrderStepOne clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(orderButton))
                .click();

        return new OrderStepOne(driver);
    }
}