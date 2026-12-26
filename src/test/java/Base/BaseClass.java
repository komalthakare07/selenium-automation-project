package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

// BASE CLASS: opens and closes the browser
public class BaseClass {

    // one browser, used by all other classes
    public static WebDriver driver;

    // open Chrome and go to ParaBank
    public static void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
    }

    // close Chrome
    public static void closeBrowser() {
        driver.quit();
    }
}
