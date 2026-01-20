package listeners;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG Listener
 * Implements ITestListener to handle test execution events
 */
public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        logger.info("Test Suite '{}' started", context.getName());
        logger.info("Test Suite contains {} tests", context.getAllTestMethods().length);
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Test Suite '{}' finished", context.getName());
        logger.info("Passed tests: {}", context.getPassedTests().size());
        logger.info("Failed tests: {}", context.getFailedTests().size());
        logger.info("Skipped tests: {}", context.getSkippedTests().size());
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getName();
        logger.info("Test '{}' started", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getName();
        long duration = result.getEndMillis() - result.getStartMillis();
        logger.info("Test '{}' passed in {} ms", testName, duration);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getName();
        long duration = result.getEndMillis() - result.getStartMillis();
        logger.error("Test '{}' failed in {} ms", testName, duration);

        if (result.getThrowable() != null) {
            logger.error("Failure reason: {}", result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getName();
        logger.warn("Test '{}' skipped", testName);

        if (result.getThrowable() != null) {
            logger.warn("Skip reason: {}", result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        String testName = result.getName();
        logger.warn("Test '{}' failed but within success percentage", testName);
    }
}