package Listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

// LISTENER: TestNG calls these methods by itself
public class TestListener implements ITestListener {

    // when a scenario begins
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("STARTED: " + result.getParameters()[0]);
    }

    // when a scenario passes
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("PASSED: " + result.getParameters()[0]);
    }

    // when a scenario fails
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("FAILED: " + result.getParameters()[0]);
    }
}
