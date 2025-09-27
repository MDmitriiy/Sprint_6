package PageObject.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderStepTwo {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы
    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodDropdown = By.className("Dropdown-root");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    //Локатор кнопки заказать
    private final By orderButton = By.xpath("//*[@id=\"root\"]/div/div[2]/div[3]/button[2]");
    //Локатор кнопки подтверждени заказа
    private final By confirmYesButton = By.xpath("//button[text()='Да']");

    public OrderStepTwo(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public OrderFinished fillAndSubmitSecondStep(String date, String period, String color, String comment) {
        driver.findElement(dateField).sendKeys(date);
        selectColor(color);
        driver.findElement(commentField).sendKeys(comment);
        selectRentalPeriod(period);
        driver.findElement(orderButton).click();
        driver.findElement(confirmYesButton).click();
        return new OrderFinished(driver);
    }
    private void selectColor(String color) {
        By checkboxLocator = By.id(color);
        wait.until(ExpectedConditions.elementToBeClickable(checkboxLocator)).click();
    }
    private void selectRentalPeriod(String rentalPeriod) {
        driver.findElement(rentalPeriodDropdown).click();
        By periodLocator = By.xpath(String.format("//div[text()='%s']", rentalPeriod));
        wait.until(ExpectedConditions.visibilityOfElementLocated(periodLocator)).click();
    }
}