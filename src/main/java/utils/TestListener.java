package utils;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Custom TestNG Listener to monitor test lifecycle and handle screenshot capture on failures.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("========== Starting Test: " + result.getName() + " ==========");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[PASS] Test Passed: " + result.getName() + " (Execution Time: " + (result.getEndMillis() - result.getStartMillis()) + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println("--------------------------------------------------");
        System.err.println("[FAIL] Test Failed: " + result.getName());
        System.err.println("Failure Reason: " + result.getThrowable());
        System.err.println("Execution Time: " + (result.getEndMillis() - result.getStartMillis()) + " ms");
        System.err.println("--------------------------------------------------");

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) currentClass).getDriver();
            if (driver != null) {
                String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getName());
                if (screenshotPath != null) {
                    System.out.println("Failure screenshot saved at: " + screenshotPath);
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[SKIP] Test Skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("========== Test Suite Started: " + context.getName() + " ==========");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("========== Test Suite Finished: " + context.getName() + " ==========");
    }
}
