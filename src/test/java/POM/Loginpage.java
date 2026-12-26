package POM;

import org.openqa.selenium.By;
import Utils.WaitUtil;

// PAGE CLASS: login box and logout link
public class Loginpage {

    public void login(String username, String password) {
        Utils.WaitUtil.type(By.name("username"), username);
        Utils.WaitUtil.type(By.name("password"), password);
        Utils.WaitUtil.click(By.cssSelector("input[value='Log In']"));
    }

    public void logout() {
        Utils.WaitUtil.click(By.linkText("Log Out"));
    }

    // true if login worked
    public boolean isOverviewShown() {
        By heading = By.xpath("//h1[contains(text(),'Accounts Overview')]");
        return Utils.WaitUtil.waitFor(heading).isDisplayed();
    }

    // true if a login error is shown
    public boolean isErrorShown() {
        return Utils.WaitUtil.waitFor(By.cssSelector("#rightPanel .error")).isDisplayed();
    }
}
