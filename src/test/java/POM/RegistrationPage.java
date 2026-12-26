package POM;

import java.util.Map;
import org.openqa.selenium.By;
import Utils.WaitUtil;

// PAGE OBJECT CLASS: Handles actions and verifications on the ParaBank "Register" page
public class RegistrationPage {

    // Opens the registration form, fills in customer details from bank.feature, and submits
    public void register(String username, Map<String, String> data) {
        WaitUtil.click(By.linkText("Register"));

        // Enter personal and address details passed from bank.feature
        WaitUtil.type(By.id("customer.firstName"), data.get("firstName"));
        WaitUtil.type(By.id("customer.lastName"), data.get("lastName"));
        WaitUtil.type(By.id("customer.address.street"), data.get("street"));
        WaitUtil.type(By.id("customer.address.city"), data.get("city"));
        WaitUtil.type(By.id("customer.address.state"), data.get("state"));
        WaitUtil.type(By.id("customer.address.zipCode"), data.get("zipCode"));
        WaitUtil.type(By.id("customer.phoneNumber"), data.get("phone"));
        WaitUtil.type(By.id("customer.ssn"), data.get("ssn"));

        // Enter dynamic username and password from bank.feature
        String password = data.get("password");
        WaitUtil.type(By.id("customer.username"), username);
        WaitUtil.type(By.id("customer.password"), password);
        WaitUtil.type(By.id("repeatedPassword"), password);

        WaitUtil.click(By.cssSelector("input[value='Register']"));
    }

    // Verifies whether the account creation confirmation message is displayed
    public boolean isRegistered() {
        By message = By.xpath("//p[contains(text(),'account was created successfully')]");
        return WaitUtil.waitFor(message).isDisplayed();
    }
}