package page_object.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class OrderStepOne {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы полей
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroDropdown = By.className("select-search__input");
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //Локатор кнопки
    private final By nextButton = By.xpath("//button[text()='Далее']");

    public OrderStepOne(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public OrderStepTwo fillAndSubmitForm(String name, String surname, String address, String metro, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(phoneField).sendKeys(phone);
        selectMetroStation(metro);
        driver.findElement(nextButton).click();
        return new OrderStepTwo(driver);
    }

    private void selectMetroStation(String station) {
        WebElement dropdown = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(metroDropdown));
        dropdown.click();
        driver.findElement(metroDropdown).sendKeys(station);
        driver.findElement(By.xpath("/html/body/div/div/div[2]/div[2]/div[4]/div[1]/div[2]/ul/li[1]/button/div[2]")).click();
    }
}