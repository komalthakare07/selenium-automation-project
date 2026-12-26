package POM;

import org.openqa.selenium.By;
import Utils.WaitUtil;

// PAGE OBJECT CLASS: Handles actions and verifications on the ParaBank "Transfer Funds" page
public class TransferPage {

    // Navigates to Transfer Funds, waits for accounts to populate, and submits the transfer amount
    public void transfer(String amount) {
        // Click the "Transfer Funds" link in the left navigation menu
        WaitUtil.click(By.linkText("Transfer Funds"));

        // Wait until the From and To account dropdown options finish loading asynchronously
        WaitUtil.waitFor(By.cssSelector("#fromAccountId option"));
        WaitUtil.waitFor(By.cssSelector("#toAccountId option"));

        // Enter the transfer amount (passed from bank.feature via Step_Def)
        WaitUtil.type(By.id("amount"), amount);

        // Click the "Transfer" submit button
        WaitUtil.click(By.cssSelector("input[value='Transfer']"));
    }

    // Verifies whether the "Transfer Complete!" confirmation heading is visible on screen
    public boolean isComplete() {
        By heading = By.xpath("//h1[contains(text(),'Transfer Complete')]");
        return WaitUtil.waitFor(heading).isDisplayed();
    }
}