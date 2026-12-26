package Runner;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import POM.Loginpage;
import POM.RegistrationPage;
import POM.TransferPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

// STEP DEFINITIONS: Connects bank.feature data and steps to Page Objects
public class Step_Def {

    RegistrationPage registerPage;
    Loginpage loginPage;
    TransferPage transferPage;

    // Dynamic username ensures a unique registration for every scenario run
    String username = "u" + System.currentTimeMillis();
    String validPassword;

    @Given("a new customer registers with details:")
    public void registerCustomer(DataTable dataTable) {
        registerPage = new RegistrationPage();
        loginPage = new Loginpage();
        transferPage = new TransferPage();

        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        Map<String, String> customerData = rows.get(0);
        validPassword = customerData.get("password");

        registerPage.register(username, customerData);
        Assert.assertTrue(registerPage.isRegistered());
    }

    @When("the customer logs out and logs in with valid password")
    public void logOutAndLogIn() {
        loginPage.logout();
        loginPage.login(username, validPassword);
    }

    @Then("the accounts overview is shown")
    public void checkOverview() {
        Assert.assertTrue(loginPage.isOverviewShown());
    }

    @When("the customer transfers {string}")
    public void transferMoney(String amount) {
        transferPage.transfer(amount);
    }

    @Then("the transfer is complete")
    public void checkTransfer() {
        Assert.assertTrue(transferPage.isComplete());
    }

    @When("the customer logs out and uses wrong password {string}")
    public void useWrongPassword(String badPassword) {
        loginPage.logout();
        loginPage.login(username, badPassword);
    }

    @Then("a login error is shown")
    public void checkError() {
        Assert.assertTrue(loginPage.isErrorShown());
    }
}