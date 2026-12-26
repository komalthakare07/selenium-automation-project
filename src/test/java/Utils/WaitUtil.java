package Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;

// UTILITY CLASS: common actions used by all pages
public class WaitUtil {

    // wait (up to 20 seconds) until the element is on the screen
    public static WebElement waitFor(By locator) {
        WebDriverWait wait = new WebDriverWait(BaseClass.driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // wait, then type text
    public static void type(By locator, String text) {
        waitFor(locator).sendKeys(text);
    }

    // wait, then click
    public static void click(By locator) {
        waitFor(locator).click();
    }
}