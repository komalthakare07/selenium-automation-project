package Hooks;

import java.io.IOException;

import Base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import Utils.SS_Util;

// HOOKS: run before and after every scenario
public class hook {

    @Before
    public void start() {
        BaseClass.openBrowser();
    }

    @After
    public void finish(Scenario scenario) throws IOException {
        try {
            // take a screenshot before closing, and add it to the report
            byte[] picture = SS_Util.takeScreenshot();
            scenario.attach(picture, "image/png", "screenshot");
        } finally {
            // always close the browser, even if the screenshot fails
            BaseClass.closeBrowser();
        }
    }
}