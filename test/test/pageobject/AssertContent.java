package pageobject;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

public class AssertContent {
    public static void assertContent(WebElement content, int index, String expected) {
        Assertions.assertAll(
                () -> Assertions.assertTrue(content.isDisplayed(),
                        "Контент не отображается для элемента " + index),
                () -> Assertions.assertEquals(expected, content.getText().trim(),
                        "Несоответствие текста для элемента " + index)
        );
    }
}