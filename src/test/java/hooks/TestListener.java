package hooks;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utils.LoggerUtils;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

	public void onTestStart(ITestResult result) {
        LoggerUtils.info("TEST STARTED: " + result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        LoggerUtils.info("TEST PASSED: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        LoggerUtils.error("TEST FAILED: " + result.getName());
        ScreenshotUtils.takeScreenshot(result.getName());
    }

    public void onTestSkipped(ITestResult result) {
        LoggerUtils.warn("TEST SKIPPED: " + result.getName());
    }

    public void onFinish(ITestContext context) {
        LoggerUtils.info("TEST EXECUTION FINISHED");
    }
	}




